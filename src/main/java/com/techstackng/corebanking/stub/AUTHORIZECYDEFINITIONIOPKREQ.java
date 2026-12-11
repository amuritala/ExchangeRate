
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
 *                   <element name="Ccy-Defn-IO" type="{http://fcubs.ofss.com/service/FCUBSCcyService}CYDefinition-Authorize-IO-Type"/>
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
@XmlRootElement(name = "AUTHORIZECYDEFINITION_IOPK_REQ")
public class AUTHORIZECYDEFINITIONIOPKREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected AUTHORIZECYDEFINITIONIOPKREQ.FCUBSBODY fcubsbody;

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
     *     {@link AUTHORIZECYDEFINITIONIOPKREQ.FCUBSBODY }
     *     
     */
    public AUTHORIZECYDEFINITIONIOPKREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Sets the value of the fcubsbody property.
     * 
     * @param value
     *     allowed object is
     *     {@link AUTHORIZECYDEFINITIONIOPKREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(AUTHORIZECYDEFINITIONIOPKREQ.FCUBSBODY value) {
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
     *         <element name="Ccy-Defn-IO" type="{http://fcubs.ofss.com/service/FCUBSCcyService}CYDefinition-Authorize-IO-Type"/>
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
        "ccyDefnIO"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Ccy-Defn-IO", required = true)
        protected CYDefinitionAuthorizeIOType ccyDefnIO;

        /**
         * Gets the value of the ccyDefnIO property.
         * 
         * @return
         *     possible object is
         *     {@link CYDefinitionAuthorizeIOType }
         *     
         */
        public CYDefinitionAuthorizeIOType getCcyDefnIO() {
            return ccyDefnIO;
        }

        /**
         * Sets the value of the ccyDefnIO property.
         * 
         * @param value
         *     allowed object is
         *     {@link CYDefinitionAuthorizeIOType }
         *     
         */
        public void setCcyDefnIO(CYDefinitionAuthorizeIOType value) {
            this.ccyDefnIO = value;
        }

    }

}
