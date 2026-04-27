package org.dromara.ygm.mall.domain.bo;

public class YgmMallCategoryBo {

    private Long parentId;
    private String categoryName;

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}

