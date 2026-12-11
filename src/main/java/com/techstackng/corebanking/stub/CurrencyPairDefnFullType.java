
package com.techstackng.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CurrencyPairDefn-Full-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="CurrencyPairDefn-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CCY1" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CCY2" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CCY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="QUOTATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="SPREAD_DEFN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="POINTS_MULTIPLIER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CCY_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCYDESC2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="THROUGH_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAINT_COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MAINT_COUNTRY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DIRECT_SPREAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "CurrencyPairDefn-Full-Type", propOrder = {
    "ccy1",
    "ccy2",
    "ccycode",
    "quotation",
    "noofunits",
    "spreaddefn",
    "pointsmultiplier",
    "ccydesc",
    "ccydesc2",
    "ccyname",
    "throughccy",
    "maintcountry",
    "maintcountryname",
    "directspread",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "modno",
    "txnstat",
    "authstat",
    "udfdetails"
})
public class CurrencyPairDefnFullType {

    @XmlElement(name = "CCY1", required = true)
    protected String ccy1;
    @XmlElement(name = "CCY2", required = true)
    protected String ccy2;
    @XmlElement(name = "CCY_CODE")
    protected String ccycode;
    @XmlElement(name = "QUOTATION")
    protected String quotation;
    @XmlElement(name = "NO_OF_UNITS")
    protected BigDecimal noofunits;
    @XmlElement(name = "SPREAD_DEFN")
    protected String spreaddefn;
    @XmlElement(name = "POINTS_MULTIPLIER")
    protected BigDecimal pointsmultiplier;
    @XmlElement(name = "CCY_DESC")
    protected String ccydesc;
    @XmlElement(name = "CCYDESC2")
    protected String ccydesc2;
    @XmlElement(name = "CCY_NAME")
    protected String ccyname;
    @XmlElement(name = "THROUGH_CCY")
    protected String throughccy;
    @XmlElement(name = "MAINT_COUNTRY", required = true)
    protected String maintcountry;
    @XmlElement(name = "MAINT_COUNTRY_NAME")
    protected String maintcountryname;
    @XmlElement(name = "DIRECT_SPREAD")
    protected String directspread;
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
    @XmlElement(name = "UDFDETAILS")
    protected List<UDFDETAILSType2> udfdetails;

    /**
     * Gets the value of the ccy1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCY1() {
        return ccy1;
    }

    /**
     * Sets the value of the ccy1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCY1(String value) {
        this.ccy1 = value;
    }

    /**
     * Gets the value of the ccy2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCY2() {
        return ccy2;
    }

    /**
     * Sets the value of the ccy2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCY2(String value) {
        this.ccy2 = value;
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
     * Gets the value of the quotation property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQUOTATION() {
        return quotation;
    }

    /**
     * Sets the value of the quotation property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQUOTATION(String value) {
        this.quotation = value;
    }

    /**
     * Gets the value of the noofunits property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOOFUNITS() {
        return noofunits;
    }

    /**
     * Sets the value of the noofunits property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOOFUNITS(BigDecimal value) {
        this.noofunits = value;
    }

    /**
     * Gets the value of the spreaddefn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSPREADDEFN() {
        return spreaddefn;
    }

    /**
     * Sets the value of the spreaddefn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSPREADDEFN(String value) {
        this.spreaddefn = value;
    }

    /**
     * Gets the value of the pointsmultiplier property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPOINTSMULTIPLIER() {
        return pointsmultiplier;
    }

    /**
     * Sets the value of the pointsmultiplier property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPOINTSMULTIPLIER(BigDecimal value) {
        this.pointsmultiplier = value;
    }

    /**
     * Gets the value of the ccydesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYDESC() {
        return ccydesc;
    }

    /**
     * Sets the value of the ccydesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYDESC(String value) {
        this.ccydesc = value;
    }

    /**
     * Gets the value of the ccydesc2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYDESC2() {
        return ccydesc2;
    }

    /**
     * Sets the value of the ccydesc2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYDESC2(String value) {
        this.ccydesc2 = value;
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
     * Gets the value of the throughccy property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTHROUGHCCY() {
        return throughccy;
    }

    /**
     * Sets the value of the throughccy property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTHROUGHCCY(String value) {
        this.throughccy = value;
    }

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
     * Gets the value of the maintcountryname property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAINTCOUNTRYNAME() {
        return maintcountryname;
    }

    /**
     * Sets the value of the maintcountryname property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAINTCOUNTRYNAME(String value) {
        this.maintcountryname = value;
    }

    /**
     * Gets the value of the directspread property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDIRECTSPREAD() {
        return directspread;
    }

    /**
     * Sets the value of the directspread property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDIRECTSPREAD(String value) {
        this.directspread = value;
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

}
