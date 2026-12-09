**Functional Requirements  
**  
Functional requirements describe the specific services, operations, and
functionalities that the Multi-Vendor E-commerce Management System must
provide to its users. They define how different actors interact with the
system to accomplish their tasks and achieve their goals.  
  
In this project, functional requirements are presented in the form of
user stories. Each user story identifies the user role, the
functionality they need, and the benefit they expect from that
functionality.  
  
The user stories are organized into nine major epics: User
Authentication & Role Management, Vendor Management, Product Management,
Shopping Cart Management, Order Management, Payment Management, Delivery
Management, Reviews & Ratings, and Admin Management.  
  
The following tables present the functional requirements of the proposed
system using the standard user story format: As a \[user\], I want
\[goal\], so that \[benefit\].

\# EM01 User Authentication & Role Management

|               |                                      |                                                                                                                                             |
|---------------|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------|
| User story ID | User story Title                     | Description                                                                                                                                 |
| EM01_01       | Register for account                 | As a Guest User, I want to register an account, so that I can access the marketplace according to my role.                                  |
| EM01_02       | Log In                               | As a Customer, Vendor, or Admin, I want to log in, so that I can securely access my account and authorized functions.                       |
| EM01_03       | Log Out                              | As a Customer, Vendor, or Admin, I want to log out, so that I can securely end my session.                                                  |
| EM01_04       | View My Profile                      | As a Customer, Vendor, or Admin, I want to view my profile, so that I can see my personal account information.                              |
| EM01_05       | Update My Profile                    | As a Customer, Vendor, or Admin, I want to update my profile, so that my account information remains accurate.                              |
| EM01_06       | Password Recovery                    | As a Customer, Vendor, or Admin, I want to recover my forgotten password, so that I can regain access to my account.                        |
| EM01_07       | Assign and Manage User Roles         | As an Admin, I want to assign and manage user roles, so that users receive appropriate access permissions.                                  |
| EM01_08       | Role-Based Access Control (RBAC)     | As an Admin, I want the system to enforce role-based access control, so that users can access only the functions permitted for their roles. |
| EM01_09       | Activate or Deactivate User Accounts | As an Admin, I want to activate or deactivate user accounts, so that I can control access to the marketplace.                               |

\# EM02 Vendor Management

|               |                                              |                                                                                                                                |
|---------------|----------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------|
| User story ID | User story Title                             | Description                                                                                                                    |
| EM02_01       | Submit Vendor Application                    | As a Vendor, I want to submit a vendor application, so that I can request permission to sell products on the marketplace.      |
| EM02_02       | View Vendor Application Status               | As a Vendor, I want to view my application status, so that I know whether my application is pending, approved, or rejected.    |
| EM02_03       | Review and Approve/Reject Vendor Application | As an Admin, I want to review and approve or reject vendor applications, so that only qualified applicants can become vendors. |
| EM02_04       | Create a Storefront                          | As an Approved Vendor, I want to create a storefront, so that I can display and sell my products on the marketplace.           |
| EM02_05       | Manage Store Profile                         | As a Vendor, I want to manage my store profile, so that customers can see accurate information about my store.                 |
| EM02_06       | Manage Store Status                          | As a Vendor, I want to manage my store's availability, so that I can control when customers can purchase from my store.        |
| EM02_07       | View Vendor Storefront                       | As a Customer, I want to view vendor storefronts, so that I can explore products offered by different vendors.                 |

\# EM03 Product Management

|               |                            |                                                                                                                               |
|---------------|----------------------------|-------------------------------------------------------------------------------------------------------------------------------|
| User story ID | User story Title           | Description                                                                                                                   |
| EM03_01       | Add a Product              | As a Vendor, I want to add products, so that I can offer them for sale on the marketplace.                                    |
| EM03_02       | Update Product Information | As a Vendor, I want to update my product information, so that customers can see accurate product details.                     |
| EM03_03       | Remove a Product           | As a Vendor, I want to remove my products, so that unavailable or unwanted products are no longer offered for sale.           |
| EM03_04       | View My Products           | As a Vendor, I want to view my listed products, so that I can manage the products in my store.                                |
| EM03_05       | Browse Products            | As a Customer, Guest user, I want to browse available products, so that I can discover products offered by different vendors. |
| EM03_06       | View Product Details       | As a Customer, Guest user, I want to view product details, so that I can understand a product before purchasing it.           |
| EM03_07       | Search Products            | As a Customer, Guest user, I want to search for products, so that I can quickly find specific products.                       |
| EM03_08       | Filter and Sort Products   | As a Customer, Guest user, I want to filter and sort products, so that I can find products according to my preferences.       |
| EM03_09       | Manage Product Categories  | As an Admin, I want to manage product categories, so that products are organized properly on the marketplace.                 |

\#EM04 Shopping Cart Management

|               |                           |                                                                                                                                          |
|---------------|---------------------------|------------------------------------------------------------------------------------------------------------------------------------------|
| User story ID | User story Title          | Description                                                                                                                              |
| EM04_01       | Add Product to Cart       | As a Customer, I want to add products from different vendors to my shopping cart, so that I can collect products before purchasing them. |
| EM04_02       | View Shopping Cart        | As a Customer, I want to view my shopping cart, so that I can review the products I have selected.                                       |
| EM04_03       | Update Cart Item Quantity | As a Customer, I want to update product quantities in my cart, so that I can choose the number of items I want to purchase.              |
| EM04_04       | Remove Product from Cart  | As a Customer, I want to remove products from my cart, so that I can exclude items I no longer want to purchase.                         |
| EM04_05       | Calculate Cart Total      | As a Customer, I want the system to calculate my cart total, so that I know the total cost of my selected products.                      |

\# EM05 Order Management

|               |                                        |                                                                                                                                        |
|---------------|----------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------|
| User story ID | User story Title                       | Description                                                                                                                            |
| EM05_01       | Checkout and Provide Order Information | As a Customer, I want to provide my delivery and order information during checkout, so that my order can be prepared correctly.        |
| EM05_02       | Review Order Before Placing            | As a Customer, I want to review my order before placing it, so that I can verify the selected products and order information.          |
| EM05_3        | Add Delivery Address                   | As a Customer, I want to Add my delivery address during checkout so that my ordered products can be delivered to the correct location. |
| EM05_04       | Place an Order                         | As a Customer, I want to place an order, so that I can purchase the selected products from the marketplace.                            |
| EM05_05       | View Order Confirmation                | As a Customer, I want to view my order confirmation, so that I know my order has been successfully placed.                             |
| EM05_06       | View My Orders                         | As a Customer, I want to view my order history, so that I can monitor my previous and current orders.                                  |
| EM05_07       | View Order Details                     | As a Customer, I want to view the details of an order, so that I can see its products, quantities, prices, and status.                 |
| EM05_08       | Cancel an Order                        | As a Customer, I want to cancel an eligible order, so that I can stop a purchase I no longer want.                                     |
| EM05_09       | View My Product Orders                 | As a Vendor, I want to view orders containing my products, so that I can prepare and process them.                                     |
| EM05_10       | Update Order Status                    | As a Vendor, I want to update the status of my orders, so that customers can know the progress of their orders.                        |
| EM05_11       | View and Manage All Orders             | As an Admin, I want to view and manage all marketplace orders, so that I can oversee order operations.                                 |

\# EM06 Payment Management

|               |                                      |                                                                                                                                  |
|---------------|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------|
| User story ID | User story Title                     | Description                                                                                                                      |
| EM06_01       | Make Payment                         | As a Customer, I want to make a payment for my order, so that I can complete my purchase.                                        |
| EM06_02       | View Payment Confirmation            | As a Customer, I want to view payment confirmation, so that I know whether my payment was successful.                            |
| EM06_03       | View Payment History                 | As a Customer, I want to view my payment history, so that I can review my previous transactions.                                 |
| EM06_04       | Retry Failed Payment                 | As a Customer, I want to retry a failed payment, so that I can complete my purchase.                                             |
| EM06_05       | Request Refund                       | As a Customer, I want to request a refund, so that I can receive my money back when a valid refund reason exists.                |
| EM06_06       | Manage Refunds                       | As an Admin, I want to review and manage refund requests, so that I can handle customer refund claims.                           |
| EM06_07       | View and Manage Payment Transactions | As an Admin, I want to view and manage payment transactions, so that I can monitor marketplace payments.                         |
| EM06_08       | Request vendor cash out              | As a vendor I want to request a cash out of my available earnings, so that I can receive the money earned from selling products. |

\# EM07 Delivery Management

|               |                                |                                                                                                                                 |
|---------------|--------------------------------|---------------------------------------------------------------------------------------------------------------------------------|
| User story ID | User story Title               | Description                                                                                                                     |
| EM07_01       | View Delivery Information      | As a Customer, I want to view delivery information, so that I know how my order will be delivered.                              |
| EM07_02       | Track Order Delivery Status    | As a Customer, I want to track my order delivery status, so that I can know the progress of my delivery.                        |
| EM07_03       | Manage Delivery Personnel      | As an Admin, I want to manage delivery personnel, so that delivery operations are properly organized.                           |
| EM07_04       | Assign Delivery Personnel      | As an Admin, I want to assign delivery personnel to orders, so that customer orders can be delivered.                           |
| EM07_05       | View Assigned Deliveries       | As Delivery Personnel, I want to view my assigned deliveries, so that I know which orders I am responsible for delivering.      |
| EM07_06       | Update Delivery Status         | As Delivery Personnel, I want to update delivery status, so that customers and administrators can monitor delivery progress.    |
| EM07_07       | View and Manage All Deliveries | As an Admin, I want to view and manage all deliveries, so that I can oversee marketplace delivery operations.                   |
| EM07_08       | Deliver Order To Customers     | As a Delivery personnel , I want to deliver assigned orders to customers, So that customers receive the products they purchased |

### 

\# EM08 Reviews & Ratings

|               |                                  |                                                                                                                            |
|---------------|----------------------------------|----------------------------------------------------------------------------------------------------------------------------|
| User story ID | User story Title                 | Description                                                                                                                |
| EM08_01       | Write a Product Review           | As a Customer, I want to write a review for a product I purchased, so that I can share my experience with other customers. |
| EM08_02       | Rate a Product                   | As a Customer, I want to rate a product I purchased, so that I can express my satisfaction with the product.               |
| EM08_03       | View Product Reviews and Ratings | As a Customer, I want to view product reviews and ratings, so that I can make informed purchasing decisions.               |
| EM08_04       | View Reviews And Ratings         | As a Vendor, Admin, I want to view reviews and ratings for products, so that I can understand customer feedback.           |
| EM08_05       | Manage Product Reviews           | As an Admin, I want to manage product reviews, so that I can maintain appropriate and trustworthy customer feedback.       |

\# EM09 Admin Management

|               |                                |                                                                                                                                                |
|---------------|--------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------|
| User story ID | User story Title               | Description                                                                                                                                    |
| EM09_01       | View Admin Dashboard           | As an Admin, I want to view the admin dashboard, so that I can get an overview of marketplace operations.                                      |
| EM09_02       | Manage user’s Account          | As an Administrator, I want to manage user accounts so that I can oversee registered users in the marketplace.                                 |
| EM09_03       | View Marketplace Statistics    | As an Admin, I want to view marketplace statistics, so that I can understand the marketplace's overall performance.                            |
| EM09_04       | Manage Marketplace Settings    | As an Admin, I want to manage general marketplace settings, so that I can configure the marketplace according to its operational requirements. |
| EM09_05       | Monitor Marketplace Activities | As an Admin, I want to monitor marketplace activities, so that I can oversee important operations and identify unusual activities.             |
| EM09_06       | Generate Marketplace Reports   | As an Admin, I want to generate marketplace reports, so that I can analyze marketplace performance and support administrative decisions.       |

**Detailed Use Case Specifications**

This section provides detailed specifications of the system's use cases
for the E-commerce Management System. Each use case describes how actors
interact with the system to achieve specific goals. The specifications
include a brief description, actors, preconditions, basic flow,
alternative flows, Postconditions, and additional notes.  
These specifications provide a clear understanding of the system's
expected behavior and serve as a foundation for developing the use case
diagram and behavioral diagrams, including activity and sequence
diagrams.

UC01 – Register an Account

|                                      |                                                                                                                                                                   |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Register an Account                                                                                                                                               |
| Brief Description                    | Allows customers and vendors to create accounts.                                                                                                                  |
| Actor(s)                             | Guest User                                                                                                                                                        |
| Preconditions                        | Guest User does not already have an account.                                                                                                                      |
| Basic Flow                           | 1\. User submits registration information. \<br\>2. System validates the information. \<br\>3. System creates the account. \<br\>4. System confirms registration. |
| Alternative Flows                    | 2a. Invalid information: system requests correction. \<br\>2b. Account already exists: system informs the user.                                                   |
| Postconditions / Acceptance Criteria | A valid user account is created and stored.                                                                                                                       |
| Additional Notes                     | Registration information must be protected.                                                                                                                       |

UC02 – Log In to the Marketplace

|                                      |                                                                                                                                           |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Log In                                                                                                                                    |
| Brief Description                    | Allows registered users to access the marketplace.                                                                                        |
| Actor(s)                             | Customer, Vendor, Administrator, Delivery Personnel                                                                                       |
| Preconditions                        | User has an active account.                                                                                                               |
| Basic Flow                           | 1\. User submits login credentials. \<br\>2. System verifies the credentials. \<br\>3. System grants access according to the user's role. |
| Alternative Flows                    | 2a. Incorrect credentials: system displays an error. \<br\>2b. Inactive account: system denies access.                                    |
| Postconditions / Acceptance Criteria | User successfully accesses the appropriate account area.                                                                                  |
| Additional Notes                     | Passwords must be securely stored.                                                                                                        |

UC03 – Log Out

|                                      |                                                                                                        |
|--------------------------------------|--------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Log Out                                                                                                |
| Brief Description                    | Allows authenticated users to end their sessions.                                                      |
| Actor(s)                             | Customer, Vendor, Administrator, Delivery Personnel                                                    |
| Preconditions                        | User is logged in.                                                                                     |
| Basic Flow                           | 1\. User requests to log out. \<br\>2. System terminates the session. \<br\>3. System confirms logout. |
| Alternative Flows                    | 2a. Session already expired: system redirects the user to login.                                       |
| Postconditions / Acceptance Criteria | User's authenticated session is terminated.                                                            |
| Additional Notes                     | Protected resources must not remain accessible through the terminated session.                         |

UC04 – View My Profile

|                                      |                                                                                                                                       |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View My Profile                                                                                                                       |
| Brief Description                    | Allows users to view their account information.                                                                                       |
| Actor(s)                             | Customer, Vendor, Administrator, Delivery Personnel                                                                                   |
| Preconditions                        | User is logged in.                                                                                                                    |
| Basic Flow                           | 1\. User requests to view their profile. \<br\>2. System retrieves the profile information. \<br\>3. System displays the information. |
| Alternative Flows                    | 2a. Profile information unavailable: system displays an appropriate message.                                                          |
| Postconditions / Acceptance Criteria | User's profile information is displayed.                                                                                              |
| Additional Notes                     | Users can only access their authorized profile information.                                                                           |

UC05 – Update My Profile

|                                      |                                                                                                                                                                  |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Update My Profile                                                                                                                                                |
| Brief Description                    | Allows users to modify their profile information.                                                                                                                |
| Actor(s)                             | Customer, Vendor, Administrator, Delivery Personnel                                                                                                              |
| Preconditions                        | User is logged in.                                                                                                                                               |
| Basic Flow                           | 1\. User submits updated profile information. \<br\>2. System validates the information. \<br\>3. System saves the changes. \<br\>4. System confirms the update. |
| Alternative Flows                    | 2a. Invalid information: system requests correction. \<br\>3a. Update fails: system displays an error.                                                           |
| Postconditions / Acceptance Criteria | Valid profile changes are saved.                                                                                                                                 |
| Additional Notes                     | Users can only update permitted profile fields.                                                                                                                  |

UC06 – Password Recovery

|                                      |                                                                                                                                                                                                                       |
|--------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Password Recovery                                                                                                                                                                                                     |
| Brief Description                    | Allows users who have forgotten their passwords to regain account access.                                                                                                                                             |
| Actor(s)                             | Customer, Vendor, Administrator, Delivery Personnel                                                                                                                                                                   |
| Preconditions                        | User has an existing account.                                                                                                                                                                                         |
| Basic Flow                           | 1\. User requests password recovery. \<br\>2. System verifies the account. \<br\>3. User completes verification. \<br\>4. System allows the user to set a new password. \<br\>5. System confirms the password update. |
| Alternative Flows                    | 2a. Account not found: system displays an appropriate message. \<br\>3a. Verification fails: system denies the password reset.                                                                                        |
| Postconditions / Acceptance Criteria | User's password is securely updated after successful verification.                                                                                                                                                    |
| Additional Notes                     | Password recovery must use secure verification.                                                                                                                                                                       |

UC07 – Assign and Manage User Roles

|                                      |                                                                                                                                                                                        |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Assign and Manage User Roles                                                                                                                                                           |
| Brief Description                    | Allows administrators to assign or change user roles                                                                                                                                   |
| Actor(s)                             | Administrator                                                                                                                                                                          |
| Preconditions                        | Administrator is logged in and the target user account exists.                                                                                                                         |
| Basic Flow                           | 1\. Administrator selects a user account. \<br\>2. System displays the current role. \<br\>3. Administrator assigns or changes the role. \<br\>4. System validates and saves the role. |
| Alternative Flows                    | 1a. Account not found: system displays an error. \<br\>3a. Invalid role: system rejects the assignment.                                                                                |
| Postconditions / Acceptance Criteria | The user's assigned role is correctly stored.                                                                                                                                          |
| Additional Notes                     | Only authorized administrators can manage roles.                                                                                                                                       |

UC08 Role-Based Access Control (RBAC)

|                                      |                                                                                                                                                        |
|--------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Role-Based Access Control (RBAC)                                                                                                                       |
| Brief Description                    | Ensures users access system functions according to their assigned roles.                                                                               |
| Actor(s)                             | Customer, Vendor, Administrator, Delivery Personnel                                                                                                    |
| Preconditions                        | User is authenticated and has an assigned role.                                                                                                        |
| Basic Flow                           | 1\. User requests a system function. \<br\>2. System checks the user's role and permissions. \<br\>3. System grants access if permission is available. |
| Alternative Flows                    | 3a. Permission denied: system rejects the request and displays an access-denied message.                                                               |
| Postconditions / Acceptance Criteria | Users can access only functions permitted by their roles.                                                                                              |
| Additional Notes                     | Access control must apply to protected system operations.                                                                                              |

UC09 – Activate or Deactivate User Accounts

|                                      |                                                                                                                                                                                           |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Activate or Deactivate User Accounts                                                                                                                                                      |
| Brief Description                    | Allows administrators to activate or deactivate user accounts.                                                                                                                            |
| Actor(s)                             | Administrator                                                                                                                                                                             |
| Preconditions                        | Administrator is logged in and the target account exists.                                                                                                                                 |
| Basic Flow                           | 1\. Administrator selects a user account. \<br\>2. System displays its current status. \<br\>3. Administrator selects activate or deactivate. \<br\>4. System updates the account status. |
| Alternative Flows                    | 1a. Account not found: system displays an error. \<br\>4a. Update fails: system informs the administrator.                                                                                |
| Postconditions / Acceptance Criteria | Account status is updated and access reflects the new status.                                                                                                                             |
| Additional Notes                     | Only authorized administrators can change account status.                                                                                                                                 |

UC10 – Submit Vendor Application

|                                      |                                                                                                                                                                                    |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Submit Vendor Application                                                                                                                                                          |
| Brief Description                    | Allows users to apply to become vendors.                                                                                                                                           |
| Actor(s)                             | Vendor                                                                                                                                                                             |
| Preconditions                        | User is logged in and has not submitted an application                                                                                                                             |
| Basic Flow                           | 1\. Vendor submits the required application information.\<br /\>2. System validates the information.\<br /\>3. System saves the application.\<br /\>4. System confirms submission. |
| Alternative Flows                    | 2a. Incomplete or invalid information: system requests correction.\<br /\>3a. Application already submitted: system informs the vendor.                                            |
| Postconditions / Acceptance Criteria | Vendor application is saved with a pending status.                                                                                                                                 |
| Additional Notes                     | Application information must be stored securely.                                                                                                                                   |

UC11 – View Vendor Application Status

|                                      |                                                                                                                                   |
|--------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Vendor Application Status                                                                                                    |
| Brief Description                    | Allows vendors to check the status of their applications.                                                                         |
| Actor(s)                             | Vendor                                                                                                                            |
| Preconditions                        | Vendor is logged in and has submitted an application.                                                                             |
| Basic Flow                           | 1\. Vendor requests application status.\<br /\>2. System retrieves the application.\<br /\>3. System displays its current status. |
| Alternative Flows                    | 2a. Application not found: system displays an appropriate message.                                                                |
| Postconditions / Acceptance Criteria | Vendor can view the current application status.                                                                                   |
| Additional Notes                     | Status may be pending, approved, or rejected.                                                                                     |

UC12 – Review and Approve/Reject Vendor Application

|                                      |                                                                                                                                                                                                                                           |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Review and Approve/Reject Vendor Application                                                                                                                                                                                              |
| Brief Description                    | Allows administrators to review vendor applications and make decisions                                                                                                                                                                    |
| Actor(s)                             | Administrator                                                                                                                                                                                                                             |
| Preconditions                        | Administrator is logged in and a pending application exists.                                                                                                                                                                              |
| Basic Flow                           | 1\. Administrator selects a pending application.\<br /\>2. System displays application information.\<br /\>3. Administrator reviews the application.\<br /\>4. Administrator approves or rejects it.\<br /\>5. System saves the decision. |
| Alternative Flows                    | 1a. Application not found: system displays an error.\<br /\>4a. Application requires further information: administrator leaves it pending.                                                                                                |
| Postconditions / Acceptance Criteria | Application status is updated according to the administrator's decision.                                                                                                                                                                  |
| Additional Notes                     | Only authorized administrators can review applications.                                                                                                                                                                                   |

UC13 – Create a Storefront

|                                      |                                                                                                                                                                     |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Create a Storefront                                                                                                                                                 |
| Brief Description                    | Allows approved vendors to create their online stores.                                                                                                              |
| Actor(s)                             | Approved Vendor                                                                                                                                                     |
| Preconditions                        | Vendor is logged in and approved.                                                                                                                                   |
| Basic Flow                           | 1\. Vendor submits storefront information.\<br /\>2. System validates the information.\<br /\>3. System creates the storefront.\<br /\>4. System confirms creation. |
| Alternative Flows                    | 2a. Invalid or incomplete information: system requests correction.\<br /\>3a. Storefront already exists: system informs the vendor.                                 |
| Postconditions / Acceptance Criteria | A storefront is created and associated with the vendor.                                                                                                             |
| Additional Notes                     | Each vendor can manage their own storefront.                                                                                                                        |

UC14 – Manage Store Profile

|                                      |                                                                                                                                                                                                      |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Manage Store Profile                                                                                                                                                                                 |
| Brief Description                    | Allows vendors to view and update their storefront information.                                                                                                                                      |
| Actor(s)                             | Vendor                                                                                                                                                                                               |
| Preconditions                        | Vendor is logged in and has a storefront.                                                                                                                                                            |
| Basic Flow                           | 1\. Vendor requests to manage the store profile.\<br /\>2. System displays current store information.\<br /\>3. Vendor submits updated information.\<br /\>4. System validates and saves the changes |
| Alternative Flows                    | 3a. Invalid information: system requests correction.\<br /\>4a. Update fails: system displays an error.                                                                                              |
| Postconditions / Acceptance Criteria | Valid storefront information is saved.                                                                                                                                                               |
| Additional Notes                     | Vendors can update only their own store profiles.                                                                                                                                                    |

UC15 – Manage Store Status

|                                      |                                                                                                                                                                                    |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Manage Store Status                                                                                                                                                                |
| Brief Description                    | Allows vendors to change the availability status of their storefronts.                                                                                                             |
| Actor(s)                             | Vendor                                                                                                                                                                             |
| Preconditions                        | Vendor is logged in and has an active storefront.                                                                                                                                  |
| Basic Flow                           | 1\. Vendor requests to change store status.\<br /\>2. System displays the current status.\<br /\>3. Vendor selects the new status.\<br /\>4. System updates the storefront status. |
| Alternative Flows                    | 3a. Invalid status selected: system rejects the change.\<br /\>4a. Update fails: system informs the vendor.                                                                        |
| Postconditions / Acceptance Criteria | Storefront status is updated successfully.                                                                                                                                         |
| Additional Notes                     | Store availability must be reflected to customers.                                                                                                                                 |

UC16 – View Vendor Storefront

|                                      |                                                                                                                                                     |
|--------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Vendor Storefront                                                                                                                              |
| Brief Description                    | Allows customers to view a vendor's storefront and products.                                                                                        |
| Actor(s)                             | Customer                                                                                                                                            |
| Preconditions                        | Storefront exists and is available for viewing.                                                                                                     |
| Basic Flow                           | 1\. Customer selects a vendor storefront.\<br /\>2. System retrieves storefront information and products.\<br /\>3. System displays the storefront. |
| Alternative Flows                    | 2a. Storefront not found: system displays an appropriate message.\<br /\>2b. Storefront unavailable: system informs the customer.                   |
| Postconditions / Acceptance Criteria | Customer can view the available storefront information and products.                                                                                |
| Additional Notes                     | Customers can view storefronts but cannot modify them.                                                                                              |

UC17 – Add a Product

|                                      |                                                                                                                                                                     |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Add a Product                                                                                                                                                       |
| Brief Description                    | Allows vendors to add products to their storefronts.                                                                                                                |
| Actor(s)                             | Vendor                                                                                                                                                              |
| Preconditions                        | Vendor is logged in and has an approved, active storefront.                                                                                                         |
| Basic Flow                           | 1\. Vendor submits product information.\<br /\>2. System validates the information.\<br /\>3. System saves the product.\<br /\>4. System confirms product creation. |
| Alternative Flows                    | 2a. Invalid or incomplete information: system requests correction.\<br /\>3a. Saving fails: system displays an error.                                               |
| Postconditions / Acceptance Criteria | Product is saved and associated with the vendor's storefront.                                                                                                       |
| Additional Notes                     | Product information must include required details such as name, price, and description.                                                                             |

UC18 – Update Product Information

|                                      |                                                                                                                                                                             |
|--------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Update Product Information                                                                                                                                                  |
| Brief Description                    | Allows vendors to modify their product information.                                                                                                                         |
| Actor(s)                             | Vendor                                                                                                                                                                      |
| Preconditions                        | Vendor is logged in and the product belongs to their storefront.                                                                                                            |
| Basic Flow                           | 1\. Vendor selects a product.\<br /\>2. System displays product information.\<br /\>3. Vendor submits updated information.\<br /\>4. System validates and saves the changes |
| Alternative Flows                    | 1a. Product not found: system displays an error.\<br /\>3a. Invalid information: system requests correction.                                                                |
| Postconditions / Acceptance Criteria | Valid product changes are saved.                                                                                                                                            |
| Additional Notes                     | Vendors can update only their own products.                                                                                                                                 |

UC19 – Remove a Product

|                                      |                                                                                                                                                                                     |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Remove a Product                                                                                                                                                                    |
| Brief Description                    | Allows vendors to remove products from their storefronts.                                                                                                                           |
| Actor(s)                             | Vendor                                                                                                                                                                              |
| Preconditions                        | Vendor is logged in and the product belongs to their storefront.                                                                                                                    |
| Basic Flow                           | 1\. Vendor selects a product to remove.\<br /\>2. System displays product information.\<br /\>3. Vendor confirms removal.\<br /\>4. System removes the product from the storefront. |
| Alternative Flows                    | 1a. Product not found: system displays an error.\<br /\>3a. Vendor cancels removal: system keeps the product.                                                                       |
| Postconditions / Acceptance Criteria | Product is no longer available in the storefront.                                                                                                                                   |
| Additional Notes                     | Removal must not affect historical order records.                                                                                                                                   |

UC20 – View My Products

|                                      |                                                                                                                                           |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View My Products                                                                                                                          |
| Brief Description                    | Allows vendors to view products listed in their storefronts.                                                                              |
| Actor(s)                             | Vendor                                                                                                                                    |
| Preconditions                        | Vendor is logged in and has a storefront.                                                                                                 |
| Basic Flow                           | 1\. Vendor requests to view their products.\<br /\>2. System retrieves the vendor's products.\<br /\>3. System displays the product list. |
| Alternative Flows                    | 2a. No products found: system displays an empty-list message.                                                                             |
| Postconditions / Acceptance Criteria | Vendor can view their own product list.                                                                                                   |
| Additional Notes                     | Vendors cannot view or manage another vendor's private product records.                                                                   |

UC21 – Browse Products

|                                      |                                                                                                                                      |
|--------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Browse Products                                                                                                                      |
| Brief Description                    | Allows customers to explore available marketplace products.                                                                          |
| Actor(s)                             | Customer                                                                                                                             |
| Preconditions                        | Marketplace is accessible.                                                                                                           |
| Basic Flow                           | 1\. Customer requests to browse products.\<br /\>2. System retrieves available products.\<br /\>3. System displays the product list. |
| Alternative Flows                    | 2a. No available products: system displays an appropriate message.                                                                   |
| Postconditions / Acceptance Criteria | Customer can browse available products.                                                                                              |
| Additional Notes                     | Only products available for customers to view should be displayed.                                                                   |

UC22 – View Product Details

|                                      |                                                                                                                            |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Product Details                                                                                                       |
| Brief Description                    | Allows customers to view detailed information about a selected product.                                                    |
| Actor(s)                             | Customer                                                                                                                   |
| Preconditions                        | Product exists and is available for viewing.                                                                               |
| Basic Flow                           | 1\. Customer selects a product.\<br /\>2. System retrieves its details.\<br /\>3. System displays the product information. |
| Alternative Flows                    | 2a. Product not found or unavailable: system displays an appropriate message.                                              |
| Postconditions / Acceptance Criteria | Customer can view the selected product's details.                                                                          |
| Additional Notes                     | Details may include name, description, price, images, and vendor information.                                              |

UC23 – Search Products

|                                      |                                                                                                                              |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Search Products                                                                                                              |
| Brief Description                    | Allows customers to find products using search terms.                                                                        |
| Actor(s)                             | Customer                                                                                                                     |
| Preconditions                        | Marketplace is accessible                                                                                                    |
| Basic Flow                           | 1\. Customer enters a search term.\<br /\>2. System searches available products.\<br /\>3. System displays matching results. |
| Alternative Flows                    | 2a. No matching products: system displays a no-results message.\<br /\>2b. Empty search term: system requests a search term. |
| Postconditions / Acceptance Criteria | Matching products are displayed.                                                                                             |
| Additional Notes                     | Search results should contain relevant available products.                                                                   |

UC24 – Filter and Sort Products

|                                      |                                                                                                                                                      |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Filter and Sort Products                                                                                                                             |
| Brief Description                    | Allows customers to narrow and organize product search results.                                                                                      |
| Actor(s)                             | Customer                                                                                                                                             |
| Preconditions                        | Product list or search results are available.                                                                                                        |
| Basic Flow                           | 1\. Customer selects filter or sorting options.\<br /\>2. System processes the selected options.\<br /\>3. System displays the updated product list. |
| Alternative Flows                    | 2a. No products match the selected filters: system displays a no-results message.\<br /\>2b. Invalid option: system requests a valid selection.      |
| Postconditions / Acceptance Criteria | Products are displayed according to the selected filters and sorting options.                                                                        |
| Additional Notes                     | Filtering and sorting can be applied to the available product list.                                                                                  |

UC25 – Manage Product Categories

|                                      |                                                                                                                                                                                                                                  |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Manage Product Categories                                                                                                                                                                                                        |
| Brief Description                    | Allows administrators to create, update, and remove product categories.                                                                                                                                                          |
| Actor(s)                             | Administrator                                                                                                                                                                                                                    |
| Preconditions                        | Administrator is logged in.                                                                                                                                                                                                      |
| Basic Flow                           | 1\. Administrator requests category management.\<br /\>2. System displays existing categories.\<br /\>3. Administrator selects an operation and provides category information.\<br /\>4. System validates and saves the changes. |
| Alternative Flows                    | 3a. Category not found: system displays an error.\<br /\>4a. Invalid or duplicate category: system rejects the operation.                                                                                                        |
| Postconditions / Acceptance Criteria | Product categories are correctly managed.                                                                                                                                                                                        |
| Additional Notes                     | Category changes must preserve product-category consistency.                                                                                                                                                                     |

UC26 – Add Product to Cart

|                                      |                                                                                                                                                                                   |
|--------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Add Product to Cart                                                                                                                                                               |
| Brief Description                    | Allows customers to add products to their shopping carts.                                                                                                                         |
| Actor(s)                             | Customer                                                                                                                                                                          |
| Preconditions                        | Customer is logged in and the product is available.                                                                                                                               |
| Basic Flow                           | 1\. Customer selects a product and quantity.\<br /\>2. System checks product availability.\<br /\>3. System adds the product to the cart.\<br /\>4. System confirms the addition. |
| Alternative Flows                    | 2a. Product unavailable or insufficient stock: system informs the customer.\<br /\>3a. Product already in cart: system updates its quantity according to the cart rules.          |
| Postconditions / Acceptance Criteria | Selected product is added to the customer's cart.                                                                                                                                 |
| Additional Notes                     | Cart items must retain their associated vendor information.                                                                                                                       |

UC27 – View Shopping Cart

|                                      |                                                                                                                                               |
|--------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Shopping Cart                                                                                                                            |
| Brief Description                    | Allows customers to view products currently in their carts.                                                                                   |
| Actor(s)                             | Customer                                                                                                                                      |
| Preconditions                        | Customer is logged in.                                                                                                                        |
| Basic Flow                           | 1\. Customer requests to view the cart.\<br /\>2. System retrieves cart items.\<br /\>3. System calculates and displays the cart information. |
| Alternative Flows                    | 2a. Cart is empty: system displays an empty-cart message.                                                                                     |
| Postconditions / Acceptance Criteria | Customer can view cart items and their quantities.                                                                                            |
| Additional Notes                     | Cart information must be associated with the correct customer.                                                                                |

UC28 – Update Cart Item Quantity

|                                      |                                                                                                                                                                                       |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Update Cart Item Quantity                                                                                                                                                             |
| Brief Description                    | Allows customers to change the quantity of products in their carts.                                                                                                                   |
| Actor(s)                             | Customer                                                                                                                                                                              |
| Preconditions                        | Customer is logged in and the product exists in the cart.                                                                                                                             |
| Basic Flow                           | 1\. Customer selects a cart item.\<br /\>2. Customer enters a new quantity.\<br /\>3. System validates the quantity and product availability.\<br /\>4. System updates the cart item. |
| Alternative Flows                    | 2a. Invalid quantity: system requests a valid quantity.\<br /\>3a. Insufficient stock: system informs the customer.                                                                   |
| Postconditions / Acceptance Criteria | Cart item quantity is updated successfully.                                                                                                                                           |
| Additional Notes                     | Quantity must be a valid positive value within available stock                                                                                                                        |

UC29 – Remove Product from Cart

|                                      |                                                                                                                                                                                  |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Remove Product from Cart                                                                                                                                                         |
| Brief Description                    | Allows customers to remove products from their carts.                                                                                                                            |
| Actor(s)                             | Customer                                                                                                                                                                         |
| Preconditions                        | Customer is logged in and the product exists in the cart                                                                                                                         |
| Basic Flow                           | 1\. Customer selects a cart item to remove.\<br /\>2. System identifies the selected item.\<br /\>3. Customer confirms removal.\<br /\>4. System removes the item from the cart. |
| Alternative Flows                    | 2a. Item not found: system displays an error.\<br /\>3a. Customer cancels: system keeps the item.                                                                                |
| Postconditions / Acceptance Criteria | Selected product is removed from the cart.                                                                                                                                       |
| Additional Notes                     | Other cart items must remain unchanged.                                                                                                                                          |

UC30 – Calculate Cart Total

|                                      |                                                                                                                                                                                                                        |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Calculate Cart Total                                                                                                                                                                                                   |
| Brief Description                    | Calculates the total cost of products in the customer's cart.                                                                                                                                                          |
| Actor(s)                             | Customer                                                                                                                                                                                                               |
| Preconditions                        | Customer is logged in and cart items exist.                                                                                                                                                                            |
| Basic Flow                           | 1\. Customer requests the cart total or updates the cart.\<br /\>2. System retrieves current item prices and quantities.\<br /\>3. System calculates the total amount.\<br /\>4. System displays the calculated total. |
| Alternative Flows                    | 2a. Product price or availability has changed: system updates the cart information and recalculates.\<br /\>2b. Cart is empty: system displays a zero total.                                                           |
| Postconditions / Acceptance Criteria | Cart total is calculated using the current product prices and quantities.                                                                                                                                              |
| Additional Notes                     | The total must be recalculated when cart contents or relevant prices change.                                                                                                                                           |

UC31 – Checkout and Provide Order Information

|                                      |                                                                                                                                                                                                               |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Checkout and Provide Order Information                                                                                                                                                                        |
| Brief Description                    | Allows customers to provide the information required to proceed with an order.                                                                                                                                |
| Actor(s)                             | Customer                                                                                                                                                                                                      |
| Preconditions                        | Customer is logged in and the cart contains products.                                                                                                                                                         |
| Basic Flow                           | 1\. Customer starts checkout.\<br /\>2. System retrieves cart items and checks availability.\<br /\>3. Customer provides required order and delivery information.\<br /\>4. System validates the information. |
| Alternative Flows                    | 2a. Cart is empty or a product is unavailable: system informs the customer.\<br /\>4a. Invalid or incomplete information: system requests correction.                                                         |
| Postconditions / Acceptance Criteria | Valid order information is prepared for order review.                                                                                                                                                         |
| Additional Notes                     | Products from different vendors may be included in one checkout.                                                                                                                                              |

UC32 – Review Order Before Placing

|                                      |                                                                                                                                                                                                                                          |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Review Order Before Placing                                                                                                                                                                                                              |
| Brief Description                    | Allows customers to review order information before confirming the purchase.                                                                                                                                                             |
| Actor(s)                             | Customer                                                                                                                                                                                                                                 |
| Preconditions                        | Customer has completed the checkout information.                                                                                                                                                                                         |
| Basic Flow                           | 1\. Customer requests to review the order.\<br /\>2. System retrieves order and cart information.\<br /\>3. System displays products, quantities, prices, and order information.\<br /\>4. Customer confirms the information is correct. |
| Alternative Flows                    | 3a. Product availability or price has changed: system updates the information and requests another review.\<br /\>4a. Customer wants to make changes: system returns to checkout                                                         |
| Postconditions / Acceptance Criteria | Customer has reviewed the order before placing it.                                                                                                                                                                                       |
| Additional Notes                     | The review must show the correct vendor-specific order information where applicable.                                                                                                                                                     |

UC33 – Add Delivery Address

|                                      |                                                                                                                                                                                                                                       |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Add Delivery Address                                                                                                                                                                                                                  |
| Brief Description                    | Allows customers to provide a delivery address for their orders.                                                                                                                                                                      |
| Actor(s)                             | Customer                                                                                                                                                                                                                              |
| Preconditions                        | Customer is logged in and has products in the shopping cart.                                                                                                                                                                          |
| Basic Flow                           | 1\. Customer starts checkout.\<br /\>2. System displays the delivery address form.\<br /\>3. Customer enters and submits the delivery address.\<br /\>4. System validates and saves the address with the order information.           |
| Alternative Flows                    | 3a. Invalid or incomplete address: System displays an error message and asks the Customer to correct the address.\<br /\>3b. Address not provided: System asks the Customer to provide a delivery address before continuing checkout. |
| Postconditions / Acceptance Criteria | Delivery address is saved and associated with the order.                                                                                                                                                                              |
| Additional Notes                     | A valid delivery address is required to deliver the ordered products.                                                                                                                                                                 |

UC34 – Place an Order

|                                      |                                                                                                                                                                                                                                                                                                         |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Place an Order                                                                                                                                                                                                                                                                                          |
| Brief Description                    | Allows customers to confirm and submit their purchases                                                                                                                                                                                                                                                  |
| Actor(s)                             | Customer                                                                                                                                                                                                                                                                                                |
| Preconditions                        | Customer is logged in and has reviewed valid order information.                                                                                                                                                                                                                                         |
| Basic Flow                           | 1\. Customer confirms the order.\<br /\>2. System validates the order information and product availability.\<br /\>3. System creates and saves the order.\<br /\>4. System creates separate vendor-specific orders when products come from multiple vendors.\<br /\>5. System confirms order placement. |
| Alternative Flows                    | 2a. Product unavailable or information invalid: system rejects the order and informs the customer.\<br /\>3a. Order creation fails: system displays an error.                                                                                                                                           |
| Postconditions / Acceptance Criteria | Order is successfully recorded and associated with the customer and relevant vendors.                                                                                                                                                                                                                   |
| Additional Notes                     | Payment processing is handled under Epic 6: Payment Management.                                                                                                                                                                                                                                         |

UC35 – View Order Confirmation

|                                      |                                                                                                                                                             |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Order Confirmation                                                                                                                                     |
| Brief Description                    | Allows customers to view confirmation information after placing an order                                                                                    |
| Actor(s)                             | Customer                                                                                                                                                    |
| Preconditions                        | Customer has successfully placed an order.                                                                                                                  |
| Basic Flow                           | 1\. Customer requests order confirmation.\<br /\>2. System retrieves the order information.\<br /\>3. System displays the confirmation and order reference. |
| Alternative Flows                    | 2a. Order not found: system displays an appropriate message.                                                                                                |
| Postconditions / Acceptance Criteria | Customer can view the confirmation of the placed order.                                                                                                     |
| Additional Notes                     | Confirmation must identify the relevant order or vendor-specific orders.                                                                                    |

UC36 – View My Orders

|                                      |                                                                                                                                                       |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View My Orders                                                                                                                                        |
| Brief Description                    | Allows customers to view their order history.                                                                                                         |
| Actor(s)                             | Customer                                                                                                                                              |
| Preconditions                        | Customer is logged in                                                                                                                                 |
| Basic Flow                           | 1\. Customer requests to view their orders.\<br /\>2. System retrieves orders associated with the customer.\<br /\>3. System displays the order list. |
| Alternative Flows                    | 2a. No orders found: system displays an empty-list message.                                                                                           |
| Postconditions / Acceptance Criteria | Customer can view their own order history.                                                                                                            |
| Additional Notes                     | Customers must not access another customer's orders.                                                                                                  |

UC37 – View Order Details

|                                      |                                                                                                                           |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Order Details                                                                                                        |
| Brief Description                    | Allows customers to view detailed information about a selected order.                                                     |
| Actor(s)                             | Customer                                                                                                                  |
| Preconditions                        | Customer is logged in and the selected order belongs to them.                                                             |
| Basic Flow                           | 1\. Customer selects an order.\<br /\>2. System retrieves order details.\<br /\>3. System displays the order information. |
| Alternative Flows                    | 1a. Order not found: system displays an error.\<br /\>2a. Order belongs to another customer: system denies access.        |
| Postconditions / Acceptance Criteria | Customer can view the details of their selected order.                                                                    |
| Additional Notes                     | Details may include items, quantities, amounts, and order status.                                                         |

UC38 – Cancel an Order

|                                      |                                                                                                                                                                                                                                              |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Cancel an Order                                                                                                                                                                                                                              |
| Brief Description                    | Allows customers to cancel eligible orders.                                                                                                                                                                                                  |
| Actor(s)                             | Customer                                                                                                                                                                                                                                     |
| Preconditions                        | Customer is logged in and the order belongs to them.                                                                                                                                                                                         |
| Basic Flow                           | 1\. Customer selects an order to cancel.\<br /\>2. System checks the order status and cancellation eligibility.\<br /\>3. Customer confirms cancellation.\<br /\>4. System updates the order status.\<br /\>5. System confirms cancellation. |
| Alternative Flows                    | 2a. Order is not eligible for cancellation: system informs the customer.\<br /\>3a. Customer cancels the request: system leaves the order unchanged.                                                                                         |
| Postconditions / Acceptance Criteria | Eligible order is marked as canceled.                                                                                                                                                                                                        |
| Additional Notes                     | Any required refund is handled under Epic 6: Payment Management.                                                                                                                                                                             |

UC39 – View Vendor Orders

|                                      |                                                                                                                                                        |
|--------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Vendor Orders                                                                                                                                     |
| Brief Description                    | Allows vendors to view orders containing their products.                                                                                               |
| Actor(s)                             | Vendor                                                                                                                                                 |
| Preconditions                        | Vendor is logged in and has received orders.                                                                                                           |
| Basic Flow                           | 1\. Vendor requests to view orders.\<br /\>2. System retrieves orders associated with the vendor's products.\<br /\>3. System displays the order list. |
| Alternative Flows                    | 2a. No orders found: system displays an empty-list message.                                                                                            |
| Postconditions / Acceptance Criteria | Vendor can view only their relevant or                                                                                                                 |
| Additional Notes                     | Vendors must not access another vendor's private order information.                                                                                    |

UC40 – Update Order Status

|                                      |                                                                                                                                                                                  |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Update Order Status                                                                                                                                                              |
| Brief Description                    | Allows vendors to update the status of orders containing their products.                                                                                                         |
| Actor(s)                             | Vendor                                                                                                                                                                           |
| Preconditions                        | Vendor is logged in and the order is associated with their products                                                                                                              |
| Basic Flow                           | 1\. Vendor selects an order.\<br /\>2. System displays its current status.\<br /\>3. Vendor selects a valid new status.\<br /\>4. System validates and updates the order status. |
| Alternative Flows                    | 1a. Order not found or not associated with vendor: system denies access.\<br /\>3a. Invalid status transition: system rejects the update.                                        |
| Postconditions / Acceptance Criteria | Order status is updated successfully.                                                                                                                                            |
| Additional Notes                     | Delivery progress is managed separately under Epic 7: Delivery Management.                                                                                                       |

UC41 – View and Manage All Orders

|                                      |                                                                                                                                                                                                                                                                      |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View and Manage All Orders                                                                                                                                                                                                                                           |
| Brief Description                    | Allows administrators to view and manage marketplace orders.                                                                                                                                                                                                         |
| Actor(s)                             | Administrator                                                                                                                                                                                                                                                        |
| Preconditions                        | Administrator is logged in and has the required permissions.                                                                                                                                                                                                         |
| Basic Flow                           | 1\. Administrator requests to manage orders.\<br /\>2. System retrieves marketplace orders.\<br /\>3. System displays the order list and details.\<br /\>4. Administrator selects an authorized management action.\<br /\>5. System validates and saves the changes. |
| Alternative Flows                    | 2a. No orders found: system displays an empty-list message.\<br /\>4a. Invalid or unauthorized action: system rejects the request.                                                                                                                                   |
| Postconditions / Acceptance Criteria | Administrator can view and perform authorized management actions on marketplace orders.                                                                                                                                                                              |
| Additional Notes                     | Payment and delivery operations are managed under their respective epics                                                                                                                                                                                             |

UC42 – Make Payment

|                                      |                                                                                                                                                                                                                                                                                                      |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Make Payment                                                                                                                                                                                                                                                                                         |
| Brief Description                    | Allows customers to pay for their orders.                                                                                                                                                                                                                                                            |
| Actor(s)                             | Customer, Payment Gateway                                                                                                                                                                                                                                                                            |
| Preconditions                        | Customer is logged in and has a valid order awaiting payment                                                                                                                                                                                                                                         |
| Basic Flow                           | 1\. Customer selects a payment method.\<br /\>2. System retrieves the order amount.\<br /\>3. Customer submits payment information.\<br /\>4. System sends the payment request to the payment gateway.\<br /\>5. Payment gateway processes the payment.\<br /\>6. System records the payment result. |
| Alternative Flows                    | 5a. Payment is declined: system records the failed payment and informs the customer.\<br /\>5b. Payment gateway is unavailable: system records the payment as pending or unresolved.                                                                                                                 |
| Postconditions / Acceptance Criteria | Payment result is recorded and associated with the correct order.                                                                                                                                                                                                                                    |
| Additional Notes                     | The system must prevent duplicate payment processing.                                                                                                                                                                                                                                                |

UC43 – View Payment Confirmation

|                                      |                                                                                                                                                                    |
|--------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Payment Confirmation                                                                                                                                          |
| Brief Description                    | Allows customers to view confirmation of their payment.                                                                                                            |
| Actor(s)                             | Customer                                                                                                                                                           |
| Preconditions                        | Customer has submitted a payment request.                                                                                                                          |
| Basic Flow                           | 1\. Customer requests payment confirmation.\<br /\>2. System retrieves the payment record.\<br /\>3. System displays the payment result and transaction reference. |
| Alternative Flows                    | 2a. Payment record not found: system displays an appropriate message.\<br /\>2b. Payment is still pending: system displays its pending status.                     |
| Postconditions / Acceptance Criteria | Customer can view the current result of their payment                                                                                                              |
| Additional Notes                     | Confirmation must reflect the actual payment status.                                                                                                               |

UC44 – View Payment History

|                                      |                                                                                                                                                  |
|--------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Payment History                                                                                                                             |
| Brief Description                    | Allows customers to view their previous payment transactions.                                                                                    |
| Actor(s)                             | Customer                                                                                                                                         |
| Preconditions                        | Customer is logged in.                                                                                                                           |
| Basic Flow                           | 1\. Customer requests payment history.\<br /\>2. System retrieves the customer's payment records.\<br /\>3. System displays the payment history. |
| Alternative Flows                    | 2a. No payment records found: system displays an empty-history message.                                                                          |
| Postconditions / Acceptance Criteria | Customer can view their own payment records and relevant transaction details.                                                                    |
| Additional Notes                     | Customers must not access another customer's payment history.                                                                                    |

UC45 – Retry Failed Payment

|                                      |                                                                                                                                                                                                                                                                                                          |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Retry Failed Payment                                                                                                                                                                                                                                                                                     |
| Brief Description                    | Allows customers to retry a payment that previously failed.                                                                                                                                                                                                                                              |
| Actor(s)                             | Customer, Payment Gateway                                                                                                                                                                                                                                                                                |
| Preconditions                        | Customer is logged in and has an eligible failed payment.                                                                                                                                                                                                                                                |
| Basic Flow                           | 1\. Customer selects a failed payment to retry.\<br /\>2. System retrieves the associated order and payment information.\<br /\>3. Customer confirms the retry and payment method.\<br /\>4. System sends a new payment request to the payment gateway.\<br /\>5. System records the new payment result. |
| Alternative Flows                    | 2a. Payment is not eligible for retry: system informs the customer.\<br /\>4a. Payment fails again: system records the failed attempt and informs the customer.                                                                                                                                          |
| Postconditions / Acceptance Criteria | New payment attempt and its result are recorded.                                                                                                                                                                                                                                                         |
| Additional Notes                     | A retry must not create duplicate successful payments for the same order.                                                                                                                                                                                                                                |

UC46 – Request Refund

|                                      |                                                                                                                                                                                                                                                |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Request Refund                                                                                                                                                                                                                                 |
| Brief Description                    | Allows customers to request a refund for an eligible payment.                                                                                                                                                                                  |
| Actor(s)                             | Customer                                                                                                                                                                                                                                       |
| Preconditions                        | Customer is logged in and has an eligible payment.                                                                                                                                                                                             |
| Basic Flow                           | 1\. Customer selects a payment or order.\<br /\>2. System checks refund eligibility.\<br /\>3. Customer provides the refund reason and submits the request.\<br /\>4. System records the refund request.\<br /\>5. System confirms submission. |
| Alternative Flows                    | 2a. Payment is not eligible for a refund: system informs the customer.\<br /\>3a. Required information is missing: system requests correction.                                                                                                 |
| Postconditions / Acceptance Criteria | Refund request is recorded with a pending status.                                                                                                                                                                                              |
| Additional Notes                     | Refund approval and processing are handled by authorized administrators.                                                                                                                                                                       |

UC47 – Manage Refunds

|                                      |                                                                                                                                                                                                                                                                                                                |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Manage Refunds                                                                                                                                                                                                                                                                                                 |
| Brief Description                    | Allows administrators to review and process customer refund requests.                                                                                                                                                                                                                                          |
| Actor(s)                             | Administrator, Payment Gateway                                                                                                                                                                                                                                                                                 |
| Preconditions                        | Administrator is logged in and refund requests exist.                                                                                                                                                                                                                                                          |
| Basic Flow                           | 1\. Administrator requests to view refund requests.\<br /\>2. System displays pending requests.\<br /\>3. Administrator selects a refund request.\<br /\>4. Administrator approves or rejects the request.\<br /\>5. System records the decision and processes an approved refund through the payment gateway. |
| Alternative Flows                    | 3a. Refund request not found: system displays an error.\<br /\>4a. Administrator rejects the request: system records the rejection.\<br /\>5a. Refund processing fails: system records the failure and informs the administrator                                                                               |
| Postconditions / Acceptance Criteria | Refund decision and processing result are recorded.                                                                                                                                                                                                                                                            |
| Additional Notes                     | Only authorized administrators can manage refund requests.                                                                                                                                                                                                                                                     |

UC48 – View and Manage Payment Transactions

|                                      |                                                                                                                                                                                                                                                                        |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View and Manage Payment Transactions                                                                                                                                                                                                                                   |
| Brief Description                    | Allows administrators to view and manage marketplace payment transactions.                                                                                                                                                                                             |
| Actor(s)                             | Administrator                                                                                                                                                                                                                                                          |
| Preconditions                        | Administrator is logged in and has the required permissions.                                                                                                                                                                                                           |
| Basic Flow                           | 1\. Administrator requests payment transactions.\<br /\>2. System retrieves transaction records.\<br /\>3. System displays transaction information.\<br /\>4. Administrator selects an authorized management action.\<br /\>5. System validates and saves the changes. |
| Alternative Flows                    | 2a. No transactions found: system displays an empty-list message.\<br /\>4a. Unauthorized or invalid action: system rejects the request.                                                                                                                               |
| Postconditions / Acceptance Criteria | Administrator can view and perform authorized management actions on payment transactions.                                                                                                                                                                              |
| Additional Notes                     | Transaction records must be protected and changes must be traceable.                                                                                                                                                                                                   |

UC49 – View Delivery Information

|                                      |                                                                                                                                     |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Delivery Information                                                                                                           |
| Brief Description                    | Allows customers to view delivery information associated with their orders.                                                         |
| Actor(s)                             | Customer                                                                                                                            |
| Preconditions                        | Customer is logged in and has an order with delivery information.                                                                   |
| Basic Flow                           | 1\. Customer selects an order.\<br /\>2. System retrieves its delivery information.\<br /\>3. System displays the delivery details. |
| Alternative Flows                    | 2a. Delivery information is not yet available: system informs the customer.\<br /\>2b. Order not found: system displays an error.   |
| Postconditions / Acceptance Criteria | Customer can view the available delivery information for their order.                                                               |
| Additional Notes                     | Customers can view only delivery information related to their own orders.                                                           |

UC50 – Track Order Delivery Status

|                                      |                                                                                                                                                     |
|--------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Track Order Delivery Status                                                                                                                         |
| Brief Description                    | Allows customers to check the current delivery status of their orders.                                                                              |
| Actor(s)                             | Customer                                                                                                                                            |
| Preconditions                        | Customer is logged in and the order has delivery information.                                                                                       |
| Basic Flow                           | 1\. Customer selects an order to track.\<br /\>2. System retrieves the latest delivery status.\<br /\>3. System displays the delivery progress.     |
| Alternative Flows                    | 2a. Delivery status is not available: system informs the customer.\<br /\>2b. Order has no delivery record: system displays an appropriate message. |
| Postconditions / Acceptance Criteria | Customer can view the latest recorded delivery status.                                                                                              |
| Additional Notes                     | Delivery status must reflect the latest recorded update.                                                                                            |

UC51 – Manage Delivery Personnel

|                                      |                                                                                                                                                                                                                                                       |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Manage Delivery Personnel                                                                                                                                                                                                                             |
| Brief Description                    | Allows administrators to add, view, update, and remove delivery personnel records.                                                                                                                                                                    |
| Actor(s)                             | Administrator                                                                                                                                                                                                                                         |
| Preconditions                        | Administrator is logged in and has the required permissions.                                                                                                                                                                                          |
| Basic Flow                           | 1\. Administrator requests delivery personnel management.\<br /\>2. System displays existing personnel records.\<br /\>3. Administrator selects an operation and provides the required information.\<br /\>4. System validates and saves the changes. |
| Alternative Flows                    | 3a. Personnel record not found: system displays an error.\<br /\>4a. Invalid or incomplete information: system requests correction.                                                                                                                   |
| Postconditions / Acceptance Criteria | Delivery personnel records are correctly managed.                                                                                                                                                                                                     |
| Additional Notes                     | Only authorized administrators can manage delivery personnel.                                                                                                                                                                                         |

UC52 – Assign Delivery Personnel

|                                      |                                                                                                                                                                                                                                    |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Assign Delivery Personnel                                                                                                                                                                                                          |
| Brief Description                    | Allows administrators to assign delivery personnel to orders.                                                                                                                                                                      |
| Actor(s)                             | Administrator                                                                                                                                                                                                                      |
| Preconditions                        | Administrator is logged in, an eligible delivery exists, and delivery personnel are available.                                                                                                                                     |
| Basic Flow                           | 1\. Administrator selects a delivery.\<br /\>2. System displays available delivery personnel.\<br /\>3. Administrator selects a delivery person.\<br /\>4. System validates the assignment.\<br /\>5. System saves the assignment. |
| Alternative Flows                    | 2a. No delivery personnel available: system informs the administrator.\<br /\>4a. Delivery or personnel is unavailable: system rejects the assignment.                                                                             |
| Postconditions / Acceptance Criteria | Delivery is assigned to the selected delivery person.                                                                                                                                                                              |
| Additional Notes                     | Assignment information must be available to the assigned delivery person.                                                                                                                                                          |

UC53 – View Assigned Deliveries

|                                      |                                                                                                                                                          |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Assigned Deliveries                                                                                                                                 |
| Brief Description                    | Allows delivery personnel to view deliveries assigned to them.                                                                                           |
| Actor(s)                             | Delivery Personnel                                                                                                                                       |
| Preconditions                        | Delivery personnel are logged in.                                                                                                                        |
| Basic Flow                           | 1\. Delivery personnel request assigned deliveries.\<br /\>2. System retrieves deliveries assigned to them.\<br /\>3. System displays the delivery list. |
| Alternative Flows                    | 2a. No assigned deliveries found: system displays an empty-list message.                                                                                 |
| Postconditions / Acceptance Criteria | Delivery personnel can view their assigned deliveries.                                                                                                   |
| Additional Notes                     | Delivery personnel must not access deliveries assigned to others.                                                                                        |

UC54 – Update Delivery Status

|                                      |                                                                                                                                                                                                                  |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Update Delivery Status                                                                                                                                                                                           |
| Brief Description                    | Allows delivery personnel to update the progress of assigned deliveries.                                                                                                                                         |
| Actor(s)                             | Delivery Personnel                                                                                                                                                                                               |
| Preconditions                        | Delivery personnel are logged in and the delivery is assigned to them.                                                                                                                                           |
| Basic Flow                           | 1\. Delivery personnel select an assigned delivery.\<br /\>2. System displays its current status.\<br /\>3. Delivery personnel provide the new delivery status.\<br /\>4. System validates and saves the update. |
| Alternative Flows                    | 1a. Delivery not assigned to the user: system denies access.\<br /\>3a. Invalid status transition: system rejects the update.\<br /\>4a. Update fails: system displays an error.                                 |
| Postconditions / Acceptance Criteria | Delivery status is updated and available for authorized users to view.                                                                                                                                           |
| Additional Notes                     | Delivery status updates must be recorded accurately.                                                                                                                                                             |

UC55 – View and Manage All Deliveries

|                                      |                                                                                                                                                                                                                                                                              |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View and Manage All Deliveries                                                                                                                                                                                                                                               |
| Brief Description                    | Allows administrators to view and manage marketplace deliveries                                                                                                                                                                                                              |
| Actor(s)                             | Administrator                                                                                                                                                                                                                                                                |
| Preconditions                        | Administrator is logged in and has the required permissions.                                                                                                                                                                                                                 |
| Basic Flow                           | 1\. Administrator requests to manage deliveries.\<br /\>2. System retrieves marketplace delivery records.\<br /\>3. System displays delivery information.\<br /\>4. Administrator selects an authorized management action.\<br /\>5. System validates and saves the changes. |
| Alternative Flows                    | 2a. No delivery records found: system displays an empty-list message.\<br /\>4a. Invalid or unauthorized action: system rejects the request.                                                                                                                                 |
| Postconditions / Acceptance Criteria | Administrator can view and perform authorized management actions on deliveries.                                                                                                                                                                                              |
| Additional Notes                     | Delivery assignment and personnel management are covered by their respective use cases.                                                                                                                                                                                      |

UC56 – Deliver Order to Customer

|                                      |                                                                                                                                                                                                                                                                                                          |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Deliver Order to Customer                                                                                                                                                                                                                                                                                |
| Brief Description                    | Allows delivery personnel to deliver assigned orders to customers.                                                                                                                                                                                                                                       |
| Actor(s)                             | Delivery Personnel                                                                                                                                                                                                                                                                                       |
| Preconditions                        | Delivery personnel is assigned to the order and the order is ready for delivery.                                                                                                                                                                                                                         |
| Basic Flow                           | 1\. Delivery Personnel accesses assigned deliveries.\<br /\>2. System displays the assigned orders and delivery information.\<br /\>3. Delivery Personnel delivers the selected order to the Customer.\<br /\>4. Delivery Personnel updates the delivery status, and the system records it as Delivered. |
| Alternative Flows                    | 1a. No assigned order: System displays a message indicating that no deliveries are assigned.\<br /\>3a. Delivery unsuccessful: Delivery Personnel updates the delivery status to indicate that delivery was unsuccessful, and the system records the status.                                             |
| Postconditions / Acceptance Criteria | Order is delivered to the customer and its delivery status is recorded as Delivered.                                                                                                                                                                                                                     |
| Additional Notes                     | Delivery personnel can deliver and update the status of only the orders assigned to them.                                                                                                                                                                                                                |

UC57 – Write a Product Review

|                                      |                                                                                                                                                                                                                                                |
|--------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Write a Product Review                                                                                                                                                                                                                         |
| Brief Description                    | Allows customers to write reviews about products they have purchased.                                                                                                                                                                          |
| Actor(s)                             | Customer                                                                                                                                                                                                                                       |
| Preconditions                        | Customer is logged in and has successfully purchased the product.                                                                                                                                                                              |
| Basic Flow                           | 1\. Customer selects a purchased product.\<br /\>2. System checks review eligibility.\<br /\>3. Customer writes and submits a review.\<br /\>4. System validates and saves the review.\<br /\>5. System confirms submission.                   |
| Alternative Flows                    | 2a. Product was not successfully purchased: system denies the review request.\<br /\>3a. Customer has already reviewed the purchase: system prevents a duplicate review.\<br /\>4a. Review information is invalid: system requests correction. |
| Postconditions / Acceptance Criteria | Valid review is saved and associated with the product and customer.                                                                                                                                                                            |
| Additional Notes                     | Reviews must be based on eligible purchases.                                                                                                                                                                                                   |

UC58 – Rate a Product

|                                      |                                                                                                                                                                                                                                                   |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Rate a Product                                                                                                                                                                                                                                    |
| Brief Description                    | Allows customers to give ratings to products they have purchased.                                                                                                                                                                                 |
| Actor(s)                             | Customer                                                                                                                                                                                                                                          |
| Preconditions                        | Customer is logged in and has successfully purchased the product                                                                                                                                                                                  |
| Basic Flow                           | 1\. Customer selects a purchased product.\<br /\>2. System checks rating eligibility.\<br /\>3. Customer selects a rating and submits it.\<br /\>4. System validates and saves the rating.\<br /\>5. System updates the product's average rating. |
| Alternative Flows                    | 2a. Product was not successfully purchased: system denies the rating request.\<br /\>3a. Rating is outside the allowed range: system requests a valid rating.\<br /\>4a. Duplicate rating: system prevents the duplicate submission.              |
| Postconditions / Acceptance Criteria | Rating is saved and the product's average rating is updated.                                                                                                                                                                                      |
| Additional Notes                     | Ratings must follow the marketplace's defined rating scale.                                                                                                                                                                                       |

UC59 – View Product Reviews and Ratings

|                                      |                                                                                                                                                                                                          |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Product Reviews and Ratings                                                                                                                                                                         |
| Brief Description                    | Allows customers to view reviews and ratings for products.                                                                                                                                               |
| Actor(s)                             | Customer                                                                                                                                                                                                 |
| Preconditions                        | Product exists and is available for viewing.                                                                                                                                                             |
| Basic Flow                           | 1\. Customer selects a product.\<br /\>2. Customer requests its reviews and ratings.\<br /\>3. System retrieves available reviews and ratings.\<br /\>4. System displays the reviews and average rating. |
| Alternative Flows                    | 3a. No reviews or ratings found: system displays an appropriate message.\<br /\>3b. Review information is unavailable: system informs the customer.                                                      |
| Postconditions / Acceptance Criteria | Customer can view available product reviews and ratings.                                                                                                                                                 |
| Additional Notes                     | Only reviews permitted for display should be shown.                                                                                                                                                      |

UC60 – View Reviews for My Products

|                                      |                                                                                                                                                                   |
|--------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Reviews for My Products                                                                                                                                      |
| Brief Description                    | Allows vendors to view reviews and ratings for their own products.                                                                                                |
| Actor(s)                             | Vendor                                                                                                                                                            |
| Preconditions                        | Vendor is logged in and has products with review information                                                                                                      |
| Basic Flow                           | 1\. Vendor requests product reviews.\<br /\>2. System retrieves reviews for the vendor's products.\<br /\>3. System displays reviews and ratings.                 |
| Alternative Flows                    | 2a. No reviews found: system displays an empty-list message.\<br /\>2b. Vendor requests another vendor's reviews through a restricted area: system denies access. |
| Postconditions / Acceptance Criteria | Vendor can view reviews and ratings associated with their own products.                                                                                           |
| Additional Notes                     | Vendors cannot modify customer reviews through this use case.                                                                                                     |

UC61 – Manage Product Reviews

|                                      |                                                                                                                                                                                                                                                                                 |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Manage Product Reviews                                                                                                                                                                                                                                                          |
| Brief Description                    | Allows administrators to review and manage inappropriate product reviews.                                                                                                                                                                                                       |
| Actor(s)                             | Administrator                                                                                                                                                                                                                                                                   |
| Preconditions                        | Administrator is logged in and has the required permissions.                                                                                                                                                                                                                    |
| Basic Flow                           | 1\. Administrator requests product review management.\<br /\>2. System retrieves available reviews.\<br /\>3. Administrator selects a review.\<br /\>4. Administrator approves, hides, or removes the review according to marketplace rules.\<br /\>5. System saves the action. |
| Alternative Flows                    | 3a. Review not found: system displays an error.\<br /\>4a. Unauthorized action: system rejects the request.                                                                                                                                                                     |
| Postconditions / Acceptance Criteria | Review management action is recorded and the review's display status is updated accordingly.                                                                                                                                                                                    |
| Additional Notes                     | Only authorized administrators can manage reviews.                                                                                                                                                                                                                              |

UC62 – View Admin Dashboard

|                                      |                                                                                                                                                          |
|--------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Admin Dashboard                                                                                                                                     |
| Brief Description                    | Allows administrators to view an overview of marketplace activities.                                                                                     |
| Actor(s)                             | Administrator                                                                                                                                            |
| Preconditions                        | Administrator is logged in.                                                                                                                              |
| Basic Flow                           | 1\. Administrator requests the dashboard.\<br /\>2. System retrieves relevant marketplace information.\<br /\>3. System displays the dashboard overview. |
| Alternative Flows                    | 2a. Some information is unavailable: system displays the available information and an appropriate message.                                               |
| Postconditions / Acceptance Criteria | Administrator can view the marketplace dashboard.                                                                                                        |
| Additional Notes                     | Dashboard information depends on the administrator's permissions.                                                                                        |

UC63 – Manage User Accounts

|                                      |                                                                                                                                                                                                                             |
|--------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Manage User Accounts                                                                                                                                                                                                        |
| Brief Description                    | Allows administrators to access, search, and view registered user accounts in the marketplace.                                                                                                                              |
| Actor(s)                             | Administrator                                                                                                                                                                                                               |
| Preconditions                        | Administrator is logged in and has permission to access user accounts.                                                                                                                                                      |
| Basic Flow                           | 1\. Administrator accesses the user accounts section.\<br /\>2. System displays the registered user accounts.\<br /\>3. Administrator selects a user account.\<br /\>4. System displays the selected user's account details |
| Alternative Flows                    | 2a. Search for an account: Administrator enters a search term, and the system displays matching accounts.\<br /\>2b. No matching account: System informs the Administrator that no matching account was found.              |
| Postconditions / Acceptance Criteria | Administrator can view registered user accounts, search for accounts, and view selected user account details.                                                                                                               |
| Additional Notes                     | Only authorized administrators can access user account information                                                                                                                                                          |

UC64 – View Marketplace Statistics

|                                      |                                                                                                                                                                                            |
|--------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | View Marketplace Statistics                                                                                                                                                                |
| Brief Description                    | Allows administrators to view statistical information about marketplace performance.                                                                                                       |
| Actor(s)                             | Administrator                                                                                                                                                                              |
| Preconditions                        | Administrator is logged in.                                                                                                                                                                |
| Basic Flow                           | 1\. Administrator requests marketplace statistics.\<br /\>2. System collects relevant marketplace data.\<br /\>3. System calculates the statistics.\<br /\>4. System displays the results. |
| Alternative Flows                    | 2a. Required data is unavailable: system informs the administrator.\<br /\>3a. No records are available: system displays appropriate zero or empty results.                                |
| Postconditions / Acceptance Criteria | Administrator can view available marketplace statistics.                                                                                                                                   |
| Additional Notes                     | Statistics must be calculated from recorded marketplace data.                                                                                                                              |

UC65 – Manage Marketplace Settings

|                                      |                                                                                                                                                                                                                                             |
|--------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Manage Marketplace Settings                                                                                                                                                                                                                 |
| Brief Description                    | Allows administrators to configure general marketplace settings.                                                                                                                                                                            |
| Actor(s)                             | Administrator                                                                                                                                                                                                                               |
| Preconditions                        | Administrator is logged in and has the required permissions.                                                                                                                                                                                |
| Basic Flow                           | 1\. Administrator requests marketplace settings.\<br /\>2. System displays current settings.\<br /\>3. Administrator changes the required settings.\<br /\>4. System validates and saves the changes.\<br /\>5. System confirms the update. |
| Alternative Flows                    | 3a. Invalid setting value: system requests correction.\<br /\>4a. Saving fails: system displays an error.                                                                                                                                   |
| Postconditions / Acceptance Criteria | Valid marketplace settings are saved                                                                                                                                                                                                        |
| Additional Notes                     | Only authorized administrators can change marketplace settings.                                                                                                                                                                             |

UC66 – Monitor Marketplace Activities

|                                      |                                                                                                                                                                                                           |
|--------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Monitor Marketplace Activities                                                                                                                                                                            |
| Brief Description                    | Allows administrators to monitor recorded activities within the marketplace.                                                                                                                              |
| Actor(s)                             | Administrator                                                                                                                                                                                             |
| Preconditions                        | Administrator is logged in and has the required permissions.                                                                                                                                              |
| Basic Flow                           | 1\. Administrator requests marketplace activity records.\<br /\>2. System retrieves recorded activities.\<br /\>3. System displays the activity information.\<br /\>4. Administrator reviews the records. |
| Alternative Flows                    | 2a. No activity records found: system displays an empty-list message.\<br /\>2b. Records are unavailable: system informs the administrator.                                                               |
| Postconditions / Acceptance Criteria | Administrator can review available marketplace activity records.                                                                                                                                          |
| Additional Notes                     | Activity records should support accountability and monitoring.                                                                                                                                            |

UC67 – Generate Marketplace Reports

|                                      |                                                                                                                                                                                                                                                              |
|--------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Title/ user story                    | Generate Marketplace Reports                                                                                                                                                                                                                                 |
| Brief Description                    | Allows administrators to generate reports using marketplace data.                                                                                                                                                                                            |
| Actor(s)                             | Administrator                                                                                                                                                                                                                                                |
| Preconditions                        | Administrator is logged in and relevant marketplace data is available.                                                                                                                                                                                       |
| Basic Flow                           | 1\. Administrator requests a marketplace report.\<br /\>2. Administrator selects the report type and required criteria.\<br /\>3. System retrieves the relevant data.\<br /\>4. System generates the report.\<br /\>5. System displays the generated report. |
| Alternative Flows                    | 2a. Invalid report criteria: system requests correction.\<br /\>3a. No matching data found: system informs the administrator.\<br /\>4a. Report generation fails: system displays an error.                                                                  |
| Postconditions / Acceptance Criteria | Requested report is generated from available marketplace data.                                                                                                                                                                                               |
| Additional Notes                     | Reports may cover orders, payments, vendors, products, and delivery activities.                                                                                                                                                                              |
