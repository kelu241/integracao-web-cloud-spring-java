package com.luciano.client_limit.entity;

public class Limits {

  private int inferior;

  private int superior;

  public Limits(int inferior, int superior) {
    this.inferior = inferior;
    this.superior = superior;
  }

  public Limits() {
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
