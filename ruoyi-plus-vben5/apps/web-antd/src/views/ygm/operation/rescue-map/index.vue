<template>
  <Page auto-content-height>
    <Card class="flex h-full flex-col">
      <Tabs v-model:activeKey="activeTab" class="flex-1">
        <TabPane key="map" tab="地图视图" class="h-full">
          <div class="relative h-full w-full">
            <div ref="mapRef" class="h-full w-full"></div>
            <!-- Popup -->
            <div v-if="popupVisible" class="absolute z-10 rounded bg-white p-3 shadow-lg" :style="popupStyle">
              <div class="flex items-center justify-between">
                <span class="font-bold">{{ popupData?.locationName }}</span>
                <CloseOutlined class="cursor-pointer text-gray-400 hover:text-gray-600" @click="popupVisible = false" />
              </div>
              <div class="mt-1 text-sm text-gray-600">{{ popupData?.address }}</div>
              <div class="mt-2 flex gap-2 text-xs">
                <Tag color="blue">猫咪: {{ popupData?.catCount ?? 0 }}</Tag>
                <Tag :color="popupData?.isNeutered === 1 ? 'green' : 'orange'">{{ popupData?.isNeutered === 1 ? '已绝育' : '未绝育' }}</Tag>
                <Tag :color="urgencyColor">{{ urgencyText }}</Tag>
              </div>
              <div class="mt-2">
                <a @click="handleDetail(popupData?.id)">查看详情</a>
              </div>
            </div>
          </div>
        </TabPane>

        <TabPane key="list" tab="列表视图">
          <VbenVxeGrid ref="gridRef" v-bind="gridOptions">
            <template #isNeutered="{ row }">
              <Tag :color="row.isNeutered === 1 ? 'green' : 'orange'">{{ row.isNeutered === 1 ? '已绝育' : '未绝育' }}</Tag>
            </template>

            <template #urgencyLevel="{ row }">
              <Tag :color="row.urgencyLevel === 3 ? 'red' : row.urgencyLevel === 2 ? 'orange' : 'green'">{{ row.urgencyLevel === 3 ? '紧急' : row.urgencyLevel === 2 ? '较急' : '一般' }}</Tag>
            </template>

            <template #action="{ row }">
              <Space>
                <a @click="handleDetail(row.id)">详情</a>
              </Space>
            </template>
          </VbenVxeGrid>
        </TabPane>
      </Tabs>
    </Card>

    <DetailDrawer ref="detailRef" />
  </Page>
</template>

<script lang="ts" setup>
import { computed, nextTick, onMounted, ref, watch } from 'vue';
import { Page } from '@vben/common-ui';
import { useVbenVxeGrid } from '#/adapter/vxe-table';
import { Card, Space, TabPane, Tabs, Tag } from 'antdv-next';
import { CloseOutlined } from '@antdv-next/icons';

import type { VxeGridProps } from '#/adapter/vxe-table';
import type { YgmFeedingPointVo } from '#/api/ygm/operation';
import { ygmRescueList, ygmRescueMap } from '#/api/ygm/operation';
import DetailDrawer from './detail.vue';
import { columns, querySchema } from './data';

// Map
import Map from 'ol/Map';
import View from 'ol/View';
import TileLayer from 'ol/layer/Tile';
import OSM from 'ol/source/OSM';
import { fromLonLat } from 'ol/proj';
import { Feature } from 'ol';
import Point from 'ol/geom/Point';
import VectorLayer from 'ol/layer/Vector';
import VectorSource from 'ol/source/Vector';
import { Style, Circle, Fill, Stroke } from 'ol/style';

const activeTab = ref('map');
const mapRef = ref<HTMLDivElement>();
const mapInstance = ref<Map | null>(null);
const vectorSource = ref<VectorSource | null>(null);

const popupVisible = ref(false);
const popupData = ref<YgmFeedingPointVo | null>(null);
const popupStyle = ref({ left: '0px', top: '0px' });

const detailRef = ref<InstanceType<typeof DetailDrawer>>();

// List grid
const gridRef = ref();
const gridOptions: VxeGridProps = {
  columns,
  pagerConfig: {},
  proxyConfig: {
    ajax: {
      query: async ({ page }, formValues = {}) => {
        const res = await ygmRescueList({
          ...formValues,
          pageNum: page.currentPage,
          pageSize: page.pageSize,
        }).send();
        return { result: res.rows, total: res.total };
      },
    },
  },
  rowConfig: {
    keyField: 'id',
  },
};

const [VbenVxeGrid, gridApi] = useVbenVxeGrid({
  formOptions: {
    schema: querySchema,
    showAdvancedButton: true,
  },
  gridOptions,
});

const urgencyColor = computed(() => {
  const level = popupData.value?.urgencyLevel;
  return level === 3 ? 'red' : level === 2 ? 'orange' : 'green';
});

const urgencyText = computed(() => {
  const level = popupData.value?.urgencyLevel;
  return level === 3 ? '紧急' : level === 2 ? '较急' : '一般';
});

function initMap() {
  if (!mapRef.value) return;

  vectorSource.value = new VectorSource();

  mapInstance.value = new Map({
    target: mapRef.value,
    layers: [
      new TileLayer({
        source: new OSM(),
      }),
      new VectorLayer({
        source: vectorSource.value,
        style: new Style({
          image: new Circle({
            radius: 8,
            fill: new Fill({ color: '#ff4d4f' }),
            stroke: new Stroke({ color: '#fff', width: 2 }),
          }),
        }),
      }),
    ],
    view: new View({
      center: fromLonLat([116.4074, 39.9042]),
      zoom: 10,
    }),
  });

  mapInstance.value.on('click', (evt) => {
    const feature = mapInstance.value!.forEachFeatureAtPixel(evt.pixel, (f) => f);
    if (feature) {
      const data = feature.get('data') as YgmFeedingPointVo;
      popupData.value = data;
      popupVisible.value = true;
      const pixel = mapInstance.value!.getPixelFromCoordinate(
        fromLonLat([Number(data.longitude), Number(data.latitude)])
      );
      popupStyle.value = {
        left: `${pixel[0] + 10}px`,
        top: `${pixel[1] - 10}px`,
      };
    } else {
      popupVisible.value = false;
    }
  });
}

async function loadMapData(formValues: any = {}) {
  const list = await ygmRescueMap({
    isNeutered: formValues.isNeutered,
    urgencyLevel: formValues.urgencyLevel,
  }).send();

  if (!vectorSource.value) return;
  vectorSource.value.clear();

  if (!list || list.length === 0) return;

  const features = list
    .filter((item) => item.longitude && item.latitude)
    .map((item) => {
      const feature = new Feature({
        geometry: new Point(fromLonLat([Number(item.longitude), Number(item.latitude)])),
      });
      feature.set('data', item);
      return feature;
    });

  vectorSource.value.addFeatures(features);

  // Fit view to features
  if (features.length > 0 && mapInstance.value) {
    const extent = vectorSource.value.getExtent();
    mapInstance.value.getView().fit(extent, { padding: [50, 50, 50, 50], maxZoom: 14 });
  }
}

function handleDetail(id?: number) {
  if (!id) return;
  popupVisible.value = false;
  detailRef.value?.drawerApi.open(true, { id });
}

onMounted(() => {
  nextTick(() => {
    initMap();
    loadMapData();
  });
});

watch(activeTab, (val) => {
  if (val === 'map') {
    nextTick(() => {
      if (!mapInstance.value) {
        initMap();
      } else {
        mapInstance.value.updateSize();
      }
      loadMapData();
    });
  }
});
</script>

<style lang="scss" scoped>
:deep(.ant-card-body) {
  display: flex;
  flex-direction: column;
  height: 100%;
  padding: 0;
}

:deep(.ant-tabs) {
  display: flex;
  flex-direction: column;
  height: 100%;
}

:deep(.ant-tabs-nav) {
  margin-bottom: 0;
  padding: 16px 16px 0;
}

:deep(.ant-tabs-content-holder) {
  flex: 1;
  min-height: 0;
}

:deep(.ant-tabs-content) {
  height: 100%;
}

:deep(.ant-tabs-tabpane) {
  height: 100%;
}
</style>
