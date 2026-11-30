## Overview

This repository contains the software design model and simulation of a three-sided local e-commerce and food delivery ecosystem connecting **Customers**, **Partners (restaurants/stores)**, and **Couriers**. Built around a **Layered Architecture**, the project models core workflows including catalog browsing, cart and order management, payment processing, real-time status notifications, and courier logistics.

## Key Features & Architecture

- **Layered Architecture:** Separates the UI layer, business logic layer, and data layer to support modularity and testability.
- **Core Modules:** User & Role Management, Product Catalog, Order & Cart Management, Payment System, and Logistics & Delivery.
- **Design Patterns:**
  - **Strategy Pattern:** Encapsulates interchangeable payment strategies (such as card and cash/on-delivery) behind a common `PaymentStrategy` interface.
  - **Observer Pattern:** Notifies subscribers (`KupacNotifier`) automatically when an order's (`Subject`) status changes.
- **Logistics & Dispatch Simulation:** Models order acceptance, courier availability checks with retry logic, vehicle-aware route/ETA calculation, and delivery confirmation.
- **Testing & Modeling:** Includes class diagrams, sequence diagrams (browsing/cart, order & payment, order acceptance & logistics), deterministic test cases, and Top-Down integration test scenarios.
