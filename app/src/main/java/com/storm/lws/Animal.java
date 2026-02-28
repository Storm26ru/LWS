package com.storm.lws;

public class Animal {
    private String name;
    private String type;
    private String age;
    private int imageResId;

    public Animal(String name,String type,String age,int imageResId){
        this.name =name;
        this.type = type;
        this.age = age;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getAge() {
        return age;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAge(String age) {
        this.age = age;
    }
    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

}
