package com.littlebee.dto;

/**
 * 手机信息响应VO
 */
public class MobileVO {

    private String mobileVersion;
    private String mobileName;
    private String mobileMade;
    private Float mobilePrice;
    private String mobileMess;
    private String mobilePic;
    private Integer classifyId;
    private String classifyName;

    public MobileVO() {
    }

    public MobileVO(String mobileVersion, String mobileName, String mobileMade, 
                    Float mobilePrice, String mobileMess, String mobilePic, 
                    Integer classifyId, String classifyName) {
        this.mobileVersion = mobileVersion;
        this.mobileName = mobileName;
        this.mobileMade = mobileMade;
        this.mobilePrice = mobilePrice;
        this.mobileMess = mobileMess;
        this.mobilePic = mobilePic;
        this.classifyId = classifyId;
        this.classifyName = classifyName;
    }

    public String getMobileVersion() {
        return mobileVersion;
    }

    public void setMobileVersion(String mobileVersion) {
        this.mobileVersion = mobileVersion;
    }

    public String getMobileName() {
        return mobileName;
    }

    public void setMobileName(String mobileName) {
        this.mobileName = mobileName;
    }

    public String getMobileMade() {
        return mobileMade;
    }

    public void setMobileMade(String mobileMade) {
        this.mobileMade = mobileMade;
    }

    public Float getMobilePrice() {
        return mobilePrice;
    }

    public void setMobilePrice(Float mobilePrice) {
        this.mobilePrice = mobilePrice;
    }

    public String getMobileMess() {
        return mobileMess;
    }

    public void setMobileMess(String mobileMess) {
        this.mobileMess = mobileMess;
    }

    public String getMobilePic() {
        return mobilePic;
    }

    public void setMobilePic(String mobilePic) {
        this.mobilePic = mobilePic;
    }

    public Integer getClassifyId() {
        return classifyId;
    }

    public void setClassifyId(Integer classifyId) {
        this.classifyId = classifyId;
    }

    public String getClassifyName() {
        return classifyName;
    }

    public void setClassifyName(String classifyName) {
        this.classifyName = classifyName;
    }
}
