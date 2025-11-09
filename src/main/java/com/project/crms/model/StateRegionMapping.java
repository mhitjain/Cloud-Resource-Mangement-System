package com.project.crms.model;


import jakarta.persistence.*;

@Entity
@Table(name = "STATE_REGION_MAPPING")
public class StateRegionMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "STATE_ID")
    private int stateId;

    @Column(name = "STATE_CODE", length = 2, unique = true)
    private String stateCode;

    @ManyToOne
    @JoinColumn(name = "REGION_ID")
    private Region region;


    public StateRegionMapping() {}

    // Getters and Setters
    public int getStateId() {
        return stateId;
    }

    public void setStateId(int stateId) {
        this.stateId = stateId;
    }

    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return "StateRegionMapping{" +
                "stateId=" + stateId +
                ", stateCode='" + stateCode + '\'' +
                ", region=" + region +
                '}';
    }
}