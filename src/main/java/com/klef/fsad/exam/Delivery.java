package com.klef.fsad.exam;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "delivery")
public class Delivery
{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)  // id is AUTO GENERATED
  @Column(name = "id")
  private int id;

  @Column(name = "name", nullable = false, length = 100)
  private String name;

  @Column(name = "delivery_date", nullable = false)
  private LocalDate deliveryDate;

  @Column(name = "status", nullable = false, length = 50)
  private String status;

  @Column(name = "sender_name", nullable = false, length = 100)
  private String senderName;

  @Column(name = "recipient_name", nullable = false, length = 100)
  private String recipientName;

  @Column(name = "delivery_address", nullable = false, length = 255)
  private String deliveryAddress;

  @Column(name = "weight_kg")
  private double weightKg;

  @Column(name = "tracking_number", unique = true, length = 50)
  private String trackingNumber;

  @Column(name = "delivery_charge")
  private double deliveryCharge;

  // ── Default Constructor (Hibernate requires this) ─────────────────────────
  public Delivery()
  {
  }

  // ── Parameterized Constructor ─────────────────────────────────────────────
  public Delivery(String name, LocalDate deliveryDate, String status,
                  String senderName, String recipientName, String deliveryAddress,
                  double weightKg, String trackingNumber, double deliveryCharge)
  {
    this.name            = name;
    this.deliveryDate    = deliveryDate;
    this.status          = status;
    this.senderName      = senderName;
    this.recipientName   = recipientName;
    this.deliveryAddress = deliveryAddress;
    this.weightKg        = weightKg;
    this.trackingNumber  = trackingNumber;
    this.deliveryCharge  = deliveryCharge;
  }

  // ── Getters & Setters ─────────────────────────────────────────────────────

  public int getId()
  {
    return id;
  }

  public void setId(int id)
  {
    this.id = id;
  }

  public String getName()
  {
    return name;
  }

  public void setName(String name)
  {
    this.name = name;
  }

  public LocalDate getDeliveryDate()
  {
    return deliveryDate;
  }

  public void setDeliveryDate(LocalDate deliveryDate)
  {
    this.deliveryDate = deliveryDate;
  }

  public String getStatus()
  {
    return status;
  }

  public void setStatus(String status)
  {
    this.status = status;
  }

  public String getSenderName()
  {
    return senderName;
  }

  public void setSenderName(String senderName)
  {
    this.senderName = senderName;
  }

  public String getRecipientName()
  {
    return recipientName;
  }

  public void setRecipientName(String recipientName)
  {
    this.recipientName = recipientName;
  }

  public String getDeliveryAddress()
  {
    return deliveryAddress;
  }

  public void setDeliveryAddress(String deliveryAddress)
  {
    this.deliveryAddress = deliveryAddress;
  }

  public double getWeightKg()
  {
    return weightKg;
  }

  public void setWeightKg(double weightKg)
  {
    this.weightKg = weightKg;
  }

  public String getTrackingNumber()
  {
    return trackingNumber;
  }

  public void setTrackingNumber(String trackingNumber)
  {
    this.trackingNumber = trackingNumber;
  }

  public double getDeliveryCharge()
  {
    return deliveryCharge;
  }

  public void setDeliveryCharge(double deliveryCharge)
  {
    this.deliveryCharge = deliveryCharge;
  }

  // ── toString ──────────────────────────────────────────────────────────────

  @Override
  public String toString()
  {
    return "Delivery [id=" + id
        + ", name=" + name
        + ", date=" + deliveryDate
        + ", status=" + status
        + ", sender=" + senderName
        + ", recipient=" + recipientName
        + ", address=" + deliveryAddress
        + ", weightKg=" + weightKg
        + ", tracking=" + trackingNumber
        + ", charge=" + deliveryCharge + "]";
  }
}
