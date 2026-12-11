
package com.techstackng.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CYDefinition-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="CYDefinition-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="MAINT_COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CCY_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CCY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY_COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DECIMALS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CCY_FORMAT_MASK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY_SPOT_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INTEREST_METHOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CCY_EUR_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY_TOL_LIMIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="SETTLEMENT_MSG_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INDEX_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INDEX_BASE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NLS_HR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NLS_MIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ALT_CCY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EUR_CONVERSION_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUT_OFF_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CR_AUTO_EX_RATE_LMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="DR_AUTO_EX_RATE_LMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CCY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GEN_103P" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLS_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FX_NETTING_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ISO_NUM_CCY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GEN_CUST_COV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALIDATE_50F" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMODITY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Ccy-Country-Mapping" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COUNTRY_CODE1" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="COUNTRY_DESC1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="UDFDETAILS" type="{http://fcubs.ofss.com/service/FCUBSCcyService}UDFDETAILSType2" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CYDefinition-Full-Type", propOrder = {
    "maintcountry",
    "ccycode",
    "ccyname",
    "ccycountry",
    "decimals",
    "rule",
    "unit",
    "ccyformatmask",
    "ccyspotdays",
    "interestmethod",
    "ccyeurtype",
    "ccytollimit",
    "settlementmsgdays",
    "indexflag",
    "indexbaseccy",
    "nlshr",
    "nlsmin",
    "altccycode",
    "eurconversionreqd",
    "cutoffdays",
    "crautoexratelmt",
    "drautoexratelmt",
    "ccytype",
    "gen103P",
    "clsccy",
    "fxnettingdays",
    "isonumccycode",
    "gencustcov",
    "validate50F",
    "commoditycode",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "modno",
    "txnstat",
    "authstat",
    "ccyCountryMapping",
    "udfdetails"
})
public class CYDefinitionFullType {

    @XmlElement(name = "MAINT_COUNTRY", required = true)
    protected String maintcountry;
    @XmlElement(name = "CCY_CODE", required = true)
    protected String ccycode;
    @XmlElement(name = "CCY_NAME")
    protected String ccyname;
    @XmlElement(name = "CCY_COUNTRY")
    protected String ccycountry;
    @XmlElement(name = "DECIMALS")
    protected BigDecimal decimals;
    @XmlElement(name = "RULE")
    protected String rule;
    @XmlElement(name = "UNIT")
    protected BigDecimal unit;
    @XmlElement(name = "CCY_FORMAT_MASK")
    protected String ccyformatmask;
    @XmlElement(name = "CCY_SPOT_DAYS")
    protected BigDecimal ccyspotdays;
    @XmlElement(name = "INTEREST_METHOD")
    protected BigDecimal interestmethod;
    @XmlElement(name = "CCY_EUR_TYPE")
    protected String ccyeurtype;
    @XmlElement(name = "CCY_TOL_LIMIT")
    protected BigDecimal ccytollimit;
    @XmlElement(name = "SETTLEMENT_MSG_DAYS")
    protected BigDecimal settlementmsgdays;
    @XmlElement(name = "INDEX_FLAG")
    protected String indexflag;
    @XmlElement(name = "INDEX_BASE_CCY")
    protected String indexbaseccy;
    @XmlElement(name = "NLS_HR")
    protected BigDecimal nlshr;
    @XmlElement(name = "NLS_MIN")
    protected BigDecimal nlsmin;
    @XmlElement(name = "ALT_CCY_CODE")
    protected String altccycode;
    @XmlElement(name = "EUR_CONVERSION_REQD")
    protected String eurconversionreqd;
    @XmlElement(name = "CUT_OFF_DAYS")
    protected BigDecimal cutoffdays;
    @XmlElement(name = "CR_AUTO_EX_RATE_LMT")
    protected BigDecimal crautoexratelmt;
    @XmlElement(name = "DR_AUTO_EX_RATE_LMT")
    protected BigDecimal drautoexratelmt;
    @XmlElement(name = "CCY_TYPE")
    protected String ccytype;
    @XmlElement(name = "GEN_103P")
    protected String gen103P;
    @XmlElement(name = "CLS_CCY")
    protected String clsccy;
    @XmlElement(name = "FX_NETTING_DAYS")
    protected BigDecimal fxnettingdays;
    @XmlElement(name = "ISO_NUM_CCY_CODE")
    protected String isonumccycode;
    @XmlElement(name = "GEN_CUST_COV")
    protected String gencustcov;
    @XmlElement(name = "VALIDATE_50F")
    protected String validate50F;
    @XmlElement(name = "COMMODITY_CODE")
    protected String commoditycode;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "CHECKER")
    protected String checker;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "MODNO")
    protected BigDecimal modno;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "Ccy-Country-Mapping")
    protected List<CYDefinitionFullType.CcyCountryMapping> ccyCountryMapping;
    @XmlElement(name = "UDFDETAILS")
    protected List<UDFDETAILSType2> udfdetails;

    /**
     * Gets the value of the maintcountry property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAINTCOUNTRY() {
        return maintcountry;
    }

    /**
     * Sets the value of the maintcountry property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAINTCOUNTRY(String value) {
        this.maintcountry = value;
    }

    /**
     * Gets the value of the ccycode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYCODE() {
        return ccycode;
    }

    /**
     * Sets the value of the ccycode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYCODE(String value) {
        this.ccycode = value;
    }

    /**
     * Gets the value of the ccyname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYNAME() {
        return ccyname;
    }

    /**
     * Sets the value of the ccyname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYNAME(String value) {
        this.ccyname = value;
    }

    /**
     * Gets the value of the ccycountry property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYCOUNTRY() {
        return ccycountry;
    }

    /**
     * Sets the value of the ccycountry property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYCOUNTRY(String value) {
        this.ccycountry = value;
    }

    /**
     * Gets the value of the decimals property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDECIMALS() {
        return decimals;
    }

    /**
     * Sets the value of the decimals property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDECIMALS(BigDecimal value) {
        this.decimals = value;
    }

    /**
     * Gets the value of the rule property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRULE() {
        return rule;
    }

    /**
     * Sets the value of the rule property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRULE(String value) {
        this.rule = value;
    }

    /**
     * Gets the value of the unit property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getUNIT() {
        return unit;
    }

    /**
     * Sets the value of the unit property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setUNIT(BigDecimal value) {
        this.unit = value;
    }

    /**
     * Gets the value of the ccyformatmask property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYFORMATMASK() {
        return ccyformatmask;
    }

    /**
     * Sets the value of the ccyformatmask property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYFORMATMASK(String value) {
        this.ccyformatmask = value;
    }

    /**
     * Gets the value of the ccyspotdays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCCYSPOTDAYS() {
        return ccyspotdays;
    }

    /**
     * Sets the value of the ccyspotdays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCCYSPOTDAYS(BigDecimal value) {
        this.ccyspotdays = value;
    }

    /**
     * Gets the value of the interestmethod property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getINTERESTMETHOD() {
        return interestmethod;
    }

    /**
     * Sets the value of the interestmethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setINTERESTMETHOD(BigDecimal value) {
        this.interestmethod = value;
    }

    /**
     * Gets the value of the ccyeurtype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYEURTYPE() {
        return ccyeurtype;
    }

    /**
     * Sets the value of the ccyeurtype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYEURTYPE(String value) {
        this.ccyeurtype = value;
    }

    /**
     * Gets the value of the ccytollimit property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCCYTOLLIMIT() {
        return ccytollimit;
    }

    /**
     * Sets the value of the ccytollimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCCYTOLLIMIT(BigDecimal value) {
        this.ccytollimit = value;
    }

    /**
     * Gets the value of the settlementmsgdays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSETTLEMENTMSGDAYS() {
        return settlementmsgdays;
    }

    /**
     * Sets the value of the settlementmsgdays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSETTLEMENTMSGDAYS(BigDecimal value) {
        this.settlementmsgdays = value;
    }

    /**
     * Gets the value of the indexflag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINDEXFLAG() {
        return indexflag;
    }

    /**
     * Sets the value of the indexflag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINDEXFLAG(String value) {
        this.indexflag = value;
    }

    /**
     * Gets the value of the indexbaseccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINDEXBASECCY() {
        return indexbaseccy;
    }

    /**
     * Sets the value of the indexbaseccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINDEXBASECCY(String value) {
        this.indexbaseccy = value;
    }

    /**
     * Gets the value of the nlshr property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNLSHR() {
        return nlshr;
    }

    /**
     * Sets the value of the nlshr property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNLSHR(BigDecimal value) {
        this.nlshr = value;
    }

    /**
     * Gets the value of the nlsmin property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNLSMIN() {
        return nlsmin;
    }

    /**
     * Sets the value of the nlsmin property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNLSMIN(BigDecimal value) {
        this.nlsmin = value;
    }

    /**
     * Gets the value of the altccycode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTCCYCODE() {
        return altccycode;
    }

    /**
     * Sets the value of the altccycode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTCCYCODE(String value) {
        this.altccycode = value;
    }

    /**
     * Gets the value of the eurconversionreqd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEURCONVERSIONREQD() {
        return eurconversionreqd;
    }

    /**
     * Sets the value of the eurconversionreqd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEURCONVERSIONREQD(String value) {
        this.eurconversionreqd = value;
    }

    /**
     * Gets the value of the cutoffdays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCUTOFFDAYS() {
        return cutoffdays;
    }

    /**
     * Sets the value of the cutoffdays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCUTOFFDAYS(BigDecimal value) {
        this.cutoffdays = value;
    }

    /**
     * Gets the value of the crautoexratelmt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCRAUTOEXRATELMT() {
        return crautoexratelmt;
    }

    /**
     * Sets the value of the crautoexratelmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCRAUTOEXRATELMT(BigDecimal value) {
        this.crautoexratelmt = value;
    }

    /**
     * Gets the value of the drautoexratelmt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDRAUTOEXRATELMT() {
        return drautoexratelmt;
    }

    /**
     * Sets the value of the drautoexratelmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDRAUTOEXRATELMT(BigDecimal value) {
        this.drautoexratelmt = value;
    }

    /**
     * Gets the value of the ccytype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYTYPE() {
        return ccytype;
    }

    /**
     * Sets the value of the ccytype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYTYPE(String value) {
        this.ccytype = value;
    }

    /**
     * Gets the value of the gen103P property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGEN103P() {
        return gen103P;
    }

    /**
     * Sets the value of the gen103P property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGEN103P(String value) {
        this.gen103P = value;
    }

    /**
     * Gets the value of the clsccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLSCCY() {
        return clsccy;
    }

    /**
     * Sets the value of the clsccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLSCCY(String value) {
        this.clsccy = value;
    }

    /**
     * Gets the value of the fxnettingdays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFXNETTINGDAYS() {
        return fxnettingdays;
    }

    /**
     * Sets the value of the fxnettingdays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFXNETTINGDAYS(BigDecimal value) {
        this.fxnettingdays = value;
    }

    /**
     * Gets the value of the isonumccycode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISONUMCCYCODE() {
        return isonumccycode;
    }

    /**
     * Sets the value of the isonumccycode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISONUMCCYCODE(String value) {
        this.isonumccycode = value;
    }

    /**
     * Gets the value of the gencustcov property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGENCUSTCOV() {
        return gencustcov;
    }

    /**
     * Sets the value of the gencustcov property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGENCUSTCOV(String value) {
        this.gencustcov = value;
    }

    /**
     * Gets the value of the validate50F property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVALIDATE50F() {
        return validate50F;
    }

    /**
     * Sets the value of the validate50F property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVALIDATE50F(String value) {
        this.validate50F = value;
    }

    /**
     * Gets the value of the commoditycode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMODITYCODE() {
        return commoditycode;
    }

    /**
     * Sets the value of the commoditycode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMODITYCODE(String value) {
        this.commoditycode = value;
    }

    /**
     * Gets the value of the maker property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKER() {
        return maker;
    }

    /**
     * Sets the value of the maker property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKER(String value) {
        this.maker = value;
    }

    /**
     * Gets the value of the makerstamp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERSTAMP() {
        return makerstamp;
    }

    /**
     * Sets the value of the makerstamp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERSTAMP(String value) {
        this.makerstamp = value;
    }

    /**
     * Gets the value of the checker property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKER() {
        return checker;
    }

    /**
     * Sets the value of the checker property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKER(String value) {
        this.checker = value;
    }

    /**
     * Gets the value of the checkerstamp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERSTAMP() {
        return checkerstamp;
    }

    /**
     * Sets the value of the checkerstamp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERSTAMP(String value) {
        this.checkerstamp = value;
    }

    /**
     * Gets the value of the modno property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMODNO() {
        return modno;
    }

    /**
     * Sets the value of the modno property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMODNO(BigDecimal value) {
        this.modno = value;
    }

    /**
     * Gets the value of the txnstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNSTAT() {
        return txnstat;
    }

    /**
     * Sets the value of the txnstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNSTAT(String value) {
        this.txnstat = value;
    }

    /**
     * Gets the value of the authstat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTAT() {
        return authstat;
    }

    /**
     * Sets the value of the authstat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTAT(String value) {
        this.authstat = value;
    }

    /**
     * Gets the value of the ccyCountryMapping property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ccyCountryMapping property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCcyCountryMapping().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CYDefinitionFullType.CcyCountryMapping }
     * 
     * 
     * @return
     *     The value of the ccyCountryMapping property.
     */
    public List<CYDefinitionFullType.CcyCountryMapping> getCcyCountryMapping() {
        if (ccyCountryMapping == null) {
            ccyCountryMapping = new ArrayList<>();
        }
        return this.ccyCountryMapping;
    }

    /**
     * Gets the value of the udfdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udfdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDFDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link UDFDETAILSType2 }
     * 
     * 
     * @return
     *     The value of the udfdetails property.
     */
    public List<UDFDETAILSType2> getUDFDETAILS() {
        if (udfdetails == null) {
            udfdetails = new ArrayList<>();
        }
        return this.udfdetails;
    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="COUNTRY_CODE1" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="COUNTRY_DESC1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "countrycode1",
        "countrydesc1"
    })
    public static class CcyCountryMapping {

        @XmlElement(name = "COUNTRY_CODE1", required = true)
        protected String countrycode1;
        @XmlElement(name = "COUNTRY_DESC1")
        protected String countrydesc1;

        /**
         * Gets the value of the countrycode1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRYCODE1() {
            return countrycode1;
        }

        /**
         * Sets the value of the countrycode1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRYCODE1(String value) {
            this.countrycode1 = value;
        }

        /**
         * Gets the value of the countrydesc1 property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRYDESC1() {
            return countrydesc1;
        }

        /**
         * Sets the value of the countrydesc1 property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRYDESC1(String value) {
            this.countrydesc1 = value;
        }

    }

}
