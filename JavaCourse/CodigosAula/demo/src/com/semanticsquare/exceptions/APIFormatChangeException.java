package com.semanticsquare.exceptions;

public class APIFormatChangeException extends Exception {
    private String response;
    private String elementName;
    private String partner;

    public APIFormatChangeException(String message) {
        super(message);
    }
    public APIFormatChangeException(String response, String elementName, String partner) {
        super("Response: " + response + "\nElement: " + elementName + "\nPartner: " + partner );
        this.response = response;
        this.elementName = elementName;
        this.partner = partner;
    }

    public String getPartner() {
        return partner;
    }

    public void setPartner(String partner) {
        this.partner = partner;
    }

    public String getElementName() {
        return elementName;
    }

    public void setElementName(String elementName) {
        this.elementName = elementName;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}
