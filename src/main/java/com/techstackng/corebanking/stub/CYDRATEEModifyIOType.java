
package com.techstackng.corebanking.stub;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CYDRATEE-Modify-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="CYDRATEE-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="BRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY1" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CCY2" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Ccy-Rate-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="RATETYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="MIDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BUYSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SALESPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BUYRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SALERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UNAUTHMIDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UNAUTHBUYSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UNAUTHSALESPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UNAUTHBUYRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UNAUTHSALERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INTAUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="RATESER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UNAUTHRATEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UNAUTHRATESER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "CYDRATEE-Modify-IO-Type", propOrder = {
    "brncd",
    "ccy1",
    "ccy2",
    "maker",
    "makerstamp",
    "ccyRateDetails",
    "udfdetails"
})
public class CYDRATEEModifyIOType {

    @XmlElement(name = "BRNCD")
    protected String brncd;
    @XmlElement(name = "CCY1", required = true)
    protected String ccy1;
    @XmlElement(name = "CCY2", required = true)
    protected String ccy2;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "Ccy-Rate-Details")
    protected List<CYDRATEEModifyIOType.CcyRateDetails> ccyRateDetails;
    @XmlElement(name = "UDFDETAILS")
    protected List<UDFDETAILSType2> udfdetails;

    /**
     * Gets the value of the brncd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNCD() {
        return brncd;
    }

    /**
     * Sets the value of the brncd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNCD(String value) {
        this.brncd = value;
    }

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
     * Gets the value of the ccyRateDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ccyRateDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCcyRateDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CYDRATEEModifyIOType.CcyRateDetails }
     * 
     * 
     * @return
     *     The value of the ccyRateDetails property.
     */
    public List<CYDRATEEModifyIOType.CcyRateDetails> getCcyRateDetails() {
        if (ccyRateDetails == null) {
            ccyRateDetails = new ArrayList<>();
        }
        return this.ccyRateDetails;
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
     *         <element name="RATETYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="MIDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BUYSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SALESPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BUYRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SALERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UNAUTHMIDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UNAUTHBUYSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UNAUTHSALESPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UNAUTHBUYRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UNAUTHSALERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INTAUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="RATESER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UNAUTHRATEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="UNAUTHRATESER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "ratetype",
        "midrate",
        "buysprd",
        "salesprd",
        "buyrate",
        "salerate",
        "unauthmidrate",
        "unauthbuysprd",
        "unauthsalesprd",
        "unauthbuyrate",
        "unauthsalerate",
        "intauthstat",
        "ratedate",
        "rateser",
        "unauthratedate",
        "unauthrateser"
    })
    public static class CcyRateDetails {

        @XmlElement(name = "RATETYPE", required = true)
        protected String ratetype;
        @XmlElement(name = "MIDRATE")
        protected BigDecimal midrate;
        @XmlElement(name = "BUYSPRD")
        protected BigDecimal buysprd;
        @XmlElement(name = "SALESPRD")
        protected BigDecimal salesprd;
        @XmlElement(name = "BUYRATE")
        protected BigDecimal buyrate;
        @XmlElement(name = "SALERATE")
        protected BigDecimal salerate;
        @XmlElement(name = "UNAUTHMIDRATE")
        protected BigDecimal unauthmidrate;
        @XmlElement(name = "UNAUTHBUYSPRD")
        protected BigDecimal unauthbuysprd;
        @XmlElement(name = "UNAUTHSALESPRD")
        protected BigDecimal unauthsalesprd;
        @XmlElement(name = "UNAUTHBUYRATE")
        protected BigDecimal unauthbuyrate;
        @XmlElement(name = "UNAUTHSALERATE")
        protected BigDecimal unauthsalerate;
        @XmlElement(name = "INTAUTHSTAT")
        protected String intauthstat;
        @XmlElement(name = "RATEDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar ratedate;
        @XmlElement(name = "RATESER")
        protected BigDecimal rateser;
        @XmlElement(name = "UNAUTHRATEDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar unauthratedate;
        @XmlElement(name = "UNAUTHRATESER")
        protected BigDecimal unauthrateser;

        /**
         * Gets the value of the ratetype property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATETYPE() {
            return ratetype;
        }

        /**
         * Sets the value of the ratetype property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATETYPE(String value) {
            this.ratetype = value;
        }

        /**
         * Gets the value of the midrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMIDRATE() {
            return midrate;
        }

        /**
         * Sets the value of the midrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMIDRATE(BigDecimal value) {
            this.midrate = value;
        }

        /**
         * Gets the value of the buysprd property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBUYSPRD() {
            return buysprd;
        }

        /**
         * Sets the value of the buysprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBUYSPRD(BigDecimal value) {
            this.buysprd = value;
        }

        /**
         * Gets the value of the salesprd property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSALESPRD() {
            return salesprd;
        }

        /**
         * Sets the value of the salesprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSALESPRD(BigDecimal value) {
            this.salesprd = value;
        }

        /**
         * Gets the value of the buyrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBUYRATE() {
            return buyrate;
        }

        /**
         * Sets the value of the buyrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBUYRATE(BigDecimal value) {
            this.buyrate = value;
        }

        /**
         * Gets the value of the salerate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSALERATE() {
            return salerate;
        }

        /**
         * Sets the value of the salerate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSALERATE(BigDecimal value) {
            this.salerate = value;
        }

        /**
         * Gets the value of the unauthmidrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUNAUTHMIDRATE() {
            return unauthmidrate;
        }

        /**
         * Sets the value of the unauthmidrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUNAUTHMIDRATE(BigDecimal value) {
            this.unauthmidrate = value;
        }

        /**
         * Gets the value of the unauthbuysprd property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUNAUTHBUYSPRD() {
            return unauthbuysprd;
        }

        /**
         * Sets the value of the unauthbuysprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUNAUTHBUYSPRD(BigDecimal value) {
            this.unauthbuysprd = value;
        }

        /**
         * Gets the value of the unauthsalesprd property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUNAUTHSALESPRD() {
            return unauthsalesprd;
        }

        /**
         * Sets the value of the unauthsalesprd property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUNAUTHSALESPRD(BigDecimal value) {
            this.unauthsalesprd = value;
        }

        /**
         * Gets the value of the unauthbuyrate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUNAUTHBUYRATE() {
            return unauthbuyrate;
        }

        /**
         * Sets the value of the unauthbuyrate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUNAUTHBUYRATE(BigDecimal value) {
            this.unauthbuyrate = value;
        }

        /**
         * Gets the value of the unauthsalerate property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUNAUTHSALERATE() {
            return unauthsalerate;
        }

        /**
         * Sets the value of the unauthsalerate property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUNAUTHSALERATE(BigDecimal value) {
            this.unauthsalerate = value;
        }

        /**
         * Gets the value of the intauthstat property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTAUTHSTAT() {
            return intauthstat;
        }

        /**
         * Sets the value of the intauthstat property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTAUTHSTAT(String value) {
            this.intauthstat = value;
        }

        /**
         * Gets the value of the ratedate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getRATEDATE() {
            return ratedate;
        }

        /**
         * Sets the value of the ratedate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setRATEDATE(XMLGregorianCalendar value) {
            this.ratedate = value;
        }

        /**
         * Gets the value of the rateser property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRATESER() {
            return rateser;
        }

        /**
         * Sets the value of the rateser property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRATESER(BigDecimal value) {
            this.rateser = value;
        }

        /**
         * Gets the value of the unauthratedate property.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getUNAUTHRATEDATE() {
            return unauthratedate;
        }

        /**
         * Sets the value of the unauthratedate property.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setUNAUTHRATEDATE(XMLGregorianCalendar value) {
            this.unauthratedate = value;
        }

        /**
         * Gets the value of the unauthrateser property.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUNAUTHRATESER() {
            return unauthrateser;
        }

        /**
         * Sets the value of the unauthrateser property.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUNAUTHRATESER(BigDecimal value) {
            this.unauthrateser = value;
        }

    }

}
