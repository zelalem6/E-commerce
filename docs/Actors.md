1. Introduction

E-commerce (Electronic Commerce) refers to the buying and selling of products and services through electronic networks, particularly the internet. It allows customers to browse products, place orders, and make payments online without physically visiting a store.

The E-commerce Management System is a web-based multi-vendor marketplace designed to connect customers with multiple vendors through a single platform. Vendors can register, create their own storefronts, and manage their products, while customers can browse products from different vendors, add them to a shopping cart, and place orders.

The system also provides administrative functions for managing users, vendor applications, products, orders, payments, and other marketplace activities. Additionally, it supports delivery management, customer reviews, and ratings to improve the shopping experience.

The main purpose of this project is to provide a centralized, convenient, and organized online marketplace where multiple vendors can sell their products and customers can purchase products efficiently.

The system has six main actors: Customer, Vendor, Administrator, Delivery Personnel, and Payment Gateway. Each actor interacts with the system according to their assigned responsibilities and access permissions.


2. Identification of System Actors and Their Roles

An actor is a person or an external system that interacts with the E-commerce Management System to perform specific activities or achieve particular goals.

The proposed Multi-Vendor E-commerce Management System has the following actors:

2.1 Guest User

A guest is an unregistered user who visits the marketplace without logging in or creating an account. 
git
    Roles and Responsibilities:
        •  Browse vendor storefronts.
        •  Browse, search, and filter products.  
        •  View product details.
        •  Register an account to become a registered marketplace user

2.2 Customer

A customer is a registered user who uses the marketplace to purchase products from different vendors.

    Roles and Responsibilities:
        • Register and log in to the marketplace.
        • Browse, search, filter, and view products.
        • View vendor storefront
        • Add products to the shopping cart.
        • Update product quantities and remove products from the cart.
        • Checkout and provide order information.
        • Place orders containing products from different vendors.
        • Make payments for orders.
        • View payment confirmations and payment history.
        • Request refunds when applicable.
        • View order information and track delivery status.
        • Cancel eligible orders.
        • Write product reviews and submit ratings for purchased products.

2.3 Vendor

A vendor is a registered marketplace user who sells products through their own storefront.

    Roles and Responsibilities:
        • Register and log in to the marketplace.
        • Submit a vendor application and view its approval status.
        • Create and manage a storefront.
        • Update store information and availability.
        • Add, update, and remove products.
        • View products listed in their storefront.
        • View customer orders containing their products
        • Update the status of orders assigned to them.
        • View customer reviews and ratings for their products.
        • View relevant payment information and manage vendor cash outs when applicable.


2.4 Administrator

An administrator is responsible for managing and overseeing the overall marketplace operations.

    Roles and Responsibilities:
        • Log in to the administrative section.
        • Manage user accounts and user roles.
        • Activate and deactivate user accounts.
        • Review vendor applications and approve or reject them.
        • Manage product categories.
        • Monitor and manage marketplace orders.
        • Monitor payment transactions.
        • Manage customer refund requests.
        • Manage delivery personnel and assign deliveries.
        • Monitor marketplace activities.
        • Manage general marketplace settings
        • View marketplace statistics and generate reports.
        • Manage inappropriate product reviews.


2.5 Delivery Personnel

Delivery personnel are responsible for delivering customer orders assigned to them.

    Roles and Responsibilities:
        •  Log in to the marketplace.
        • View assigned deliveries.
        • View relevant delivery and order information.
        • Update delivery status.
        • Confirm successful delivery.
        • Report unsuccessful or failed deliveries.


2.6 Payment Gateway

A payment gateway is an external system that communicates with the marketplace to process customer payments.

    Roles and Responsibilities:
        • Receive payment requests from the marketplace.
        • Process payment transactions using the selected payment method.
        • Return payment success, failure, or pending status.
        • Provide transaction references.
        • Communicate payment results to the marketplace.
        • Support refund processing when the payment provider allows it.



These six actors interact with the Multi-Vendor E-commerce Management System to perform different activities. Each actor has specific responsibilities and access permissions based on their role. The system uses Role-Based Access Control (RBAC) to ensure that actors can access only the functions permitted for their roles.

