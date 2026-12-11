
package com.techstackng.corebanking.stub;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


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
 *         <element name="FCUBS_HEADER" type="{http://fcubs.ofss.com/service/FCUBSCcyService}FCUBS_HEADERType"/>
 *         <element name="FCUBS_BODY">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="Ccy-Pair-Details-IO" type="{http://fcubs.ofss.com/service/FCUBSCcyService}CurrencyPairDefn-Reopen-IO-Type"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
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
    "fcubsheader",
    "fcubsbody"
})
@XmlRootElement(name = "REOPENCURRENCYPAIRDEFN_IOPK_REQ")
public class REOPENCURRENCYPAIRDEFNIOPKREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected REOPENCURRENCYPAIRDEFNIOPKREQ.FCUBSBODY fcubsbody;

    /**
     * Gets the value of the fcubsheader property.
     * 
     * @return
     *     possible object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public FCUBSHEADERType getFCUBSHEADER() {
        return fcubsheader;
    }

    /**
     * Sets the value of the fcubsheader property.
     * 
     * @param value
     *     allowed object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public void setFCUBSHEADER(FCUBSHEADERType value) {
        this.fcubsheader = value;
    }

    /**
     * Gets the value of the fcubsbody property.
     * 
     * @return
     *     possible object is
     *     {@link REOPENCURRENCYPAIRDEFNIOPKREQ.FCUBSBODY }
     *     
     */
    public REOPENCURRENCYPAIRDEFNIOPKREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Sets the value of the fcubsbody property.
     * 
     * @param value
     *     allowed object is
     *     {@link REOPENCURRENCYPAIRDEFNIOPKREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(REOPENCURRENCYPAIRDEFNIOPKREQ.FCUBSBODY value) {
        this.fcubsbody = value;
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
     *         <element name="Ccy-Pair-Details-IO" type="{http://fcubs.ofss.com/service/FCUBSCcyService}CurrencyPairDefn-Reopen-IO-Type"/>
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
        "ccyPairDetailsIO"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Ccy-Pair-Details-IO", required = true)
        protected CurrencyPairDefnReopenIOType ccyPairDetailsIO;

        /**
         * Gets the value of the ccyPairDetailsIO property.
         * 
         * @return
         *     possible object is
         *     {@link CurrencyPairDefnReopenIOType }
         *     
         */
        public CurrencyPairDefnReopenIOType getCcyPairDetailsIO() {
            return ccyPairDetailsIO;
        }

        /**
         * Sets the value of the ccyPairDetailsIO property.
         * 
         * @param value
         *     allowed object is
         *     {@link CurrencyPairDefnReopenIOType }
         *     
         */
        public void setCcyPairDetailsIO(CurrencyPairDefnReopenIOType value) {
            this.ccyPairDetailsIO = value;
        }

    }

}
