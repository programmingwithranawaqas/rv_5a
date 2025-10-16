package com.example.rv_5a;

public class Category {
    int category_id;
    boolean isFav;
    String imgUrl;

    public Category() {
    }

    public Category(int category_id, boolean isFav, String imgUrl) {
        this.category_id = category_id;
        this.isFav = isFav;
        this.imgUrl = imgUrl;
    }

    public int getCategory_id() {
        return category_id;
    }

    public void setCategory_id(int category_id) {
        this.category_id = category_id;
    }

    public boolean isFav() {
        return isFav;
    }

    public void setFav(boolean fav) {
        isFav = fav;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void flip()
    {
        isFav = !isFav;
    }
}
