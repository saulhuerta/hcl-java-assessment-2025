package com.hcl.models;

import java.util.HashMap;
import java.util.Map;

public class Constants {
  public static final Map<Integer, String> paymentType =
      new HashMap<Integer, String>() {
        private static final long serialVersionUID = 1L;

        {
          put(0, "Debit Card");
          put(1, "Credit Card");
          put(2, "Cash");
        }
      };

  public static final Map<Integer, String> tripType =
      new HashMap<Integer, String>() {
        private static final long serialVersionUID = 1L;

        {
          put(0, "Business");
          put(1, "Personal");
        }
      };
}
