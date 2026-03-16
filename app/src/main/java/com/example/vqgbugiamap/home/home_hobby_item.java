package com.example.vqgbugiamap.home;

public class home_hobby_item {

    private int resourced;
    private String actId;
    private String locationId;

    public int getResourced() {
        return resourced;
    }

    public void setResourced(int resourced) {
        this.resourced = resourced;
    }

    public String getActId() {
        return actId;
    }

    public void setActId(String actId) {
        this.actId = actId;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public home_hobby_item(int resourced, String actId, String locationId) {
        this.resourced = resourced;
        this.actId = actId;
        this.locationId = locationId;
    }
}
