package com.omrbranch.pageObjectManager;

import com.omrbranch.payload.AddressPayLoad;

public class PayloadObjectManager extends AddressPayLoad {
  private static PayloadObjectManager pom;
  private AddressPayLoad addressPayload;

  private PayloadObjectManager() {
  }

  public static PayloadObjectManager getPayloadInstance() {
    if (pom == null) {
      pom = new PayloadObjectManager();
    }
    return pom;
  }

  public AddressPayLoad getAddressPayload() {
    return (addressPayload == null) ? addressPayload = new AddressPayLoad() : addressPayload;
  }

}
