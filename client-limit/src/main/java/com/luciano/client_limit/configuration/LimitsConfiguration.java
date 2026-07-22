package com.luciano.client_limit.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("client-limit")
public class LimitsConfiguration {

  private int inferior;

  private int superior;

  public LimitsConfiguration() {
  }

  public LimitsConfiguration(int inferior, int superior) {
    this.inferior = inferior;
    this.superior = superior;
  }

  public int getInferior() {
    return inferior;
  }

  public void setInferior(int inferior) {
    this.inferior = inferior;
  }

  public int getSuperior() {
    return superior;
  }

  public void setSuperior(int superior) {
    this.superior = superior;
  }

}
