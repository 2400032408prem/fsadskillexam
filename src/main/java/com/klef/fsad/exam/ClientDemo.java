package com.klef.fsad.exam;

import java.time.LocalDate;

public class ClientDemo
{
  public static void main(String[] args)
  {
    DeliveryDAO dao = new DeliveryDAO();

    System.out.println("==============================");
    System.out.println("  Hibernate Delivery HQL Demo ");
    System.out.println("==============================");

    // ── I. INSERT Deliveries (id is AUTO GENERATED) ───────────────────────
    System.out.println("\n--- INSERT DELIVERIES ---");

    Delivery d1 = new Delivery(
        "Laptop Delivery",
        LocalDate.of(2024, 6, 15),
        "PENDING",
        "Ravi Kumar",
        "Ananya Sharma",
        "12-45, MG Road, Hyderabad - 500001",
        2.5,
        "TRK-1001-HYD",
        150.00);
    dao.insertDelivery(d1);
    System.out.println("Generated ID for d1 = " + d1.getId());

    Delivery d2 = new Delivery(
        "Mobile Phone Package",
        LocalDate.of(2024, 6, 16),
        "IN_TRANSIT",
        "Suresh Reddy",
        "Priya Nair",
        "78-B, Anna Salai, Chennai - 600002",
        0.8,
        "TRK-1002-CHN",
        80.00);
    dao.insertDelivery(d2);
    System.out.println("Generated ID for d2 = " + d2.getId());

    Delivery d3 = new Delivery(
        "Books Bundle",
        LocalDate.of(2024, 6, 17),
        "DELIVERED",
        "Mohan Das",
        "Kavitha Iyer",
        "5th Cross, Jayanagar, Bengaluru - 560041",
        3.2,
        "TRK-1003-BLR",
        120.00);
    dao.insertDelivery(d3);
    System.out.println("Generated ID for d3 = " + d3.getId());

    Delivery d4 = new Delivery(
        "Office Supplies",
        LocalDate.of(2024, 6, 18),
        "PENDING",
        "Arjun Menon",
        "Deepika Raj",
        "Sector 21, Noida - 201301",
        5.0,
        "TRK-1004-NOI",
        200.00);
    dao.insertDelivery(d4);
    System.out.println("Generated ID for d4 = " + d4.getId());

    Delivery d5 = new Delivery(
        "Medical Equipment",
        LocalDate.of(2024, 6, 20),
        "IN_TRANSIT",
        "Dr. Sneha Patel",
        "City Hospital",
        "Civil Lines, Pune - 411001",
        8.0,
        "TRK-1005-PUN",
        350.00);
    dao.insertDelivery(d5);
    System.out.println("Generated ID for d5 = " + d5.getId());

    // ── II. DELETE a Delivery by ID using HQL Positional Parameter ────────
    System.out.println("\n--- DELETE DELIVERY BY ID (HQL: DELETE FROM Delivery WHERE id = ?1) ---");

    int deleteId = d3.getId();   // delete the "Books Bundle" record
    System.out.println("Deleting Delivery with id = " + deleteId);
    dao.deleteDeliveryById(deleteId);

    // ── Verify Deletion ───────────────────────────────────────────────────
    System.out.println("\n--- VERIFY AFTER DELETE ---");
    dao.getDeliveryById(deleteId);   // should print: No Delivery found

    // ── Shutdown ──────────────────────────────────────────────────────────
    HibernateUtil.shutdown();
    System.out.println("\nApplication Completed Successfully.");
  }
}
