package com.littlebee.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("mobile_form")
public class MobileForm {

    @TableId("mobile_version")
    private String mobileVersion;

    @TableField("mobile_name")
    private String mobileName;

    @TableField("mobile_made")
    private String mobileMade;

    @TableField("mobile_price")
    private Float mobilePrice;

    @TableField("mobile_mess")
    private String mobileMess;

    @TableField("mobile_pic")
    private String mobilePic;

    @TableField("id")
    private Integer classifyId;

    @TableField(exist = false)
    private MobileClassify classify;

    public MobileForm() {}

    public String getMobileVersion() { return mobileVersion; }
    public void setMobileVersion(String mobileVersion) { this.mobileVersion = mobileVersion; }
    public String getMobileName() { return mobileName; }
    public void setMobileName(String mobileName) { this.mobileName = mobileName; }
    public String getMobileMade() { return mobileMade; }
    public void setMobileMade(String mobileMade) { this.mobileMade = mobileMade; }
    public Float getMobilePrice() { return mobilePrice; }
    public void setMobilePrice(Float mobilePrice) { this.mobilePrice = mobilePrice; }
    public String getMobileMess() { return mobileMess; }
    public void setMobileMess(String mobileMess) { this.mobileMess = mobileMess; }
    public String getMobilePic() { return mobilePic; }
    public void setMobilePic(String mobilePic) { this.mobilePic = mobilePic; }
    public Integer getClassifyId() { return classifyId; }
    public void setClassifyId(Integer classifyId) { this.classifyId = classifyId; }
    public MobileClassify getClassify() { return classify; }
    public void setClassify(MobileClassify classify) { this.classify = classify; }
}
