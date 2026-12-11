
package com.techstackng.corebanking.stub;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RateType-Query-IO-Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="RateType-Query-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CCYRATETYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RateType-Query-IO-Type", propOrder = {
    "ccyratetyp"
})
public class RateTypeQueryIOType {

    @XmlElement(name = "CCYRATETYP", required = true)
    protected String ccyratetyp;

    /**
     * Gets the value of the ccyratetyp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYRATETYP() {
        return ccyratetyp;
    }

    /**
     * Sets the value of the ccyratetyp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYRATETYP(String value) {
        this.ccyratetyp = value;
    }

}
