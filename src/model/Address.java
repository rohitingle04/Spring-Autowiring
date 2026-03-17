
	package model;

	public class Address {
	    private String FlatNo;
	    private String Area;
	    private String City;
	    private String PinCode;

	    public void setFlatNo(String flatNo) {
	        this.FlatNo = flatNo;
	    }
	    public void setArea(String area) {
	        this.Area = area;
	    }
	    public void setCity(String city) {
	        this.City = city;
	    }
	    public void setPinCode(String pinCode) {
	        this.PinCode = pinCode;
	    }


	    @Override
	    public String toString() {
	        return "Address [FlatNo=" + FlatNo + ", Area=" + Area + ", City=" + City + ", PinCode=" + PinCode + "]";
	    }
	}


