package com.hcl.models;


import java.util.Date;

public class Ride {

  private String error;
  private long taxiId;
  private long vendorId;
  private Date pickUpTime;
  private Date dropOffTime;
  private boolean storeAndFwdFlag;
  private long rateCodeId;
  private long PULocationId;
  private long DOLocationId;
  private int passengerCount;
  private double tripDistance;
  private double fareAmount;
  private double extraFee;
  private double mtaTax;
  private double tipAmount;
  private double tollsAmount;
  private double ehailFee;
  private double improvementSurcharge;
  private double totalAmount;
  private String paymentType;
  private String tripType;

  public Ride(String error) {
    this.error = error;
  }

  public Ride(
      long taxiId,
      long vendorId,
      Date pickUpTime,
      Date dropOffTime,
      boolean storeAndFwdFlag,
      long rateCodeId,
      long PULocationId,
      long DOLocationId,
      int passengerCount,
      double tripDistance,
      double fareAmount,
      double extraFee,
      double mtaTax,
      double tipAmount,
      double tollsAmount,
      double ehailFee,
      double improvementSurcharge,
      double totalAmount,
      String paymentType,
      String tripType) {
    this.taxiId = taxiId;
    this.vendorId = vendorId;
    this.pickUpTime = pickUpTime;
    this.dropOffTime = dropOffTime;
    this.storeAndFwdFlag = storeAndFwdFlag;
    this.rateCodeId = rateCodeId;
    this.PULocationId = PULocationId;
    this.DOLocationId = DOLocationId;
    this.passengerCount = passengerCount;
    this.tripDistance = tripDistance;
    this.fareAmount = fareAmount;
    this.extraFee = extraFee;
    this.mtaTax = mtaTax;
    this.tipAmount = tipAmount;
    this.tollsAmount = tollsAmount;
    this.ehailFee = ehailFee;
    this.improvementSurcharge = improvementSurcharge;
    this.totalAmount = totalAmount;
    this.paymentType = paymentType;
    this.tripType = tripType;
  }

  public Ride(
      long taxiId,
      long vendorId,
      Date pickUpTime,
      Date dropOffTime,
      boolean storeAndFwdFlag,
      long rateCodeId,
      long PULocationId,
      long DOLocationId,
      int passengerCount,
      double tripDistance,
      double fareAmount,
      double extraFee,
      double mtaTax,
      double tipAmount,
      double tollsAmount,
      double ehailFee,
      double improvementSurcharge,
      double totalAmount,
      int paymentType,
      int tripType) {
    this.taxiId = taxiId;
    this.vendorId = vendorId;
    this.pickUpTime = pickUpTime;
    this.dropOffTime = dropOffTime;
    this.storeAndFwdFlag = storeAndFwdFlag;
    this.rateCodeId = rateCodeId;
    this.PULocationId = PULocationId;
    this.DOLocationId = DOLocationId;
    this.passengerCount = passengerCount;
    this.tripDistance = tripDistance;
    this.fareAmount = fareAmount;
    this.extraFee = extraFee;
    this.mtaTax = mtaTax;
    this.tipAmount = tipAmount;
    this.tollsAmount = tollsAmount;
    this.ehailFee = ehailFee;
    this.improvementSurcharge = improvementSurcharge;
    this.totalAmount = totalAmount;
    setPaymentType(paymentType);
    setTripType(tripType);
  }

  public String getError() {
    return this.error;
  }

  public void setError(String error) {
    this.error = error;
  }

  public long getTaxiId() {
    return this.taxiId;
  }

  public void setTaxiId(long taxiId) {
    this.taxiId = taxiId;
  }

  public long getVendorId() {
    return this.vendorId;
  }

  public void setVendorId(long vendorId) {
    this.vendorId = vendorId;
  }

  public Date getPickUpTime() {
    return this.pickUpTime;
  }

  public void setPickUpTime(Date pickUpTime) {
    this.pickUpTime = pickUpTime;
  }

  public Date getDropOffTime() {
    return this.dropOffTime;
  }

  public void setDropOffTime(Date dropOffTime) {
    this.dropOffTime = dropOffTime;
  }

  public boolean getStoreAndFwdFlag() {
    return this.storeAndFwdFlag;
  }

  public void setStoreAndFwdFlag(boolean storeAndFwdFlag) {
    this.storeAndFwdFlag = storeAndFwdFlag;
  }

  public long getRateCodeId() {
    return this.rateCodeId;
  }

  public void setRateCodeId(long rateCodeId) {
    this.rateCodeId = rateCodeId;
  }

  public long getPULocationId() {
    return this.PULocationId;
  }

  public void setPULocationId(long PULocationId) {
    this.PULocationId = PULocationId;
  }

  public long getDOLocationId() {
    return this.DOLocationId;
  }

  public void setDOLocationId(long DOLocationId) {
    this.DOLocationId = DOLocationId;
  }

  public int getPassengerCount() {
    return this.passengerCount;
  }

  public void setPassengerCount(int passengerCount) {
    this.passengerCount = passengerCount;
  }

  public double getTripDistance() {
    return this.tripDistance;
  }

  public void setTripDistance(double tripDistance) {
    this.tripDistance = tripDistance;
  }

  public double getFareAmount() {
    return this.fareAmount;
  }

  public void setFareAmount(double fareAmount) {
    this.fareAmount = fareAmount;
  }

  public double getExtraFee() {
    return this.extraFee;
  }

  public void setExtraFee(double extraFee) {
    this.extraFee = extraFee;
  }

  public double getMtaTax() {
    return this.mtaTax;
  }

  public void setMtaTax(double mtaTax) {
    this.mtaTax = mtaTax;
  }

  public double getTipAmount() {
    return this.tipAmount;
  }

  public void setTipAmount(double tipAmount) {
    this.tipAmount = tipAmount;
  }

  public double getTollsAmount() {
    return this.tollsAmount;
  }

  public void setTollsAmount(double tollsAmount) {
    this.tollsAmount = tollsAmount;
  }

  public double getEhailFee() {
    return this.ehailFee;
  }

  public void setEhailFee(double ehailFee) {
    this.ehailFee = ehailFee;
  }

  public double getImprovementSurcharge() {
    return this.improvementSurcharge;
  }

  public void setImprovementSurcharge(double improvementSurcharge) {
    this.improvementSurcharge = improvementSurcharge;
  }

  public double getTotalAmount() {
    return this.totalAmount;
  }

  public void setTotalAmount(double totalAmount) {
    this.totalAmount = totalAmount;
  }

  public String getPaymentType() {
    return this.paymentType;
  }

  public void setPaymentType(String paymentType) {
    this.paymentType = paymentType;
  }

  public void setPaymentType(int paymentType) {
    if (Constants.paymentType.containsKey(paymentType)) {
      this.paymentType = Constants.paymentType.get(paymentType);
    }
  }

  public String getTripType() {
    return this.tripType;
  }

  public void setTripType(String tripType) {
    this.tripType = tripType;
  }

  public void setTripType(int tripType) {
    if (Constants.tripType.containsKey(tripType)) {
      this.tripType = Constants.tripType.get(tripType);
    }
  }
}
