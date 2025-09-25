package com.hcl.helpers;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.hcl.models.Ride;

public class RidesParser {

  static final String DATE_FORMAT = "yyyy-MM-dd hh:mm:ss";

  public static Ride parseFromList(List<String> line) {
    if (line.size() != 20) { // this is the number of params required for a Ride object
      return null;
    }

    Ride newRide = null;

    try {
      long taxiId = Long.parseLong(line.get(0));
      long vendorId = Long.parseLong(line.get(1));
      Date pickUpTime = new SimpleDateFormat(DATE_FORMAT).parse(line.get(2));
      Date dropOffTime = new SimpleDateFormat(DATE_FORMAT).parse(line.get(3));
      boolean storeAndFwdFlag = Boolean.parseBoolean(line.get(4));
      long rateCodeId = Long.parseLong(line.get(5));
      long PULocationId = Long.parseLong(line.get(6));
      long DOLocationId = Long.parseLong(line.get(7));
      int passengerCount = Integer.parseInt(line.get(8));
      double tripDistance = Double.parseDouble(line.get(9));
      double fareAmount = Double.parseDouble(line.get(10));
      double extraFee = Double.parseDouble(line.get(11));
      double mtaTax = Double.parseDouble(line.get(12));
      double tipAmount = Double.parseDouble(line.get(13));
      double tollsAmount = Double.parseDouble(line.get(14));
      double ehailFee = Double.parseDouble(validateStringToDouble(line.get(15)));
      double improvementSurcharge = Double.parseDouble(line.get(16));
      double totalAmount = Double.parseDouble(line.get(17));
      int paymentType = Integer.parseInt(line.get(18));
      int tripType = Integer.parseInt(line.get(19));

      newRide =
          new Ride(
              taxiId,
              vendorId,
              pickUpTime,
              dropOffTime,
              storeAndFwdFlag,
              rateCodeId,
              PULocationId,
              DOLocationId,
              passengerCount,
              tripDistance,
              fareAmount,
              extraFee,
              mtaTax,
              tipAmount,
              tollsAmount,
              ehailFee,
              improvementSurcharge,
              totalAmount,
              paymentType,
              tripType);

    } catch (Exception e) {
      newRide = new Ride(e.getMessage());
    }

    return newRide;
  }

  private static String validateStringToDouble(String toValidate) {
    return toValidate == null || toValidate.isEmpty() ? "0" : toValidate;
  }
}
