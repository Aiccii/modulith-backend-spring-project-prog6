Restaurant Management System - Feature List

Core System & Backend Features

Sign up/sign in authentication and session management

Create restaurant: (data persistence)

Edit dish as draft: without affecting live menu (draft state management)

Publish/unpublish dish logic

Apply all pending dish changes in one action: (batch operations)

Schedule publishes/unpublishes at chosen time: (scheduled jobs)

Mark dish out of stock/back in stock: (inventory state)

Set opening hours and manual open/close: (business rules)

Auto-decline orders without decision within 5 minutes: (background job/cron)

Price range evolution tracking: (analytics/reporting)

Enforce max 10 dishes available at any moment: (business rule validation)

Publish messages to delivery service: (message queue/API)

Consume delivery service messages: (message queue/webhook)

Allow ordering without signup/signin: (guest checkout logic)

Enforce one restaurant per owner: (business rule)

Adjust price range criteria: (configuration/admin feature)

Frontend & Backend Features

Sign up/sign in to access management area

Frontend: Login forms, auth state, routing

Backend: Authentication, authorization, session management

Accept or reject orders with reason

Frontend: Order management UI, reason input form

Backend: Order status updates, notification triggers

Mark accepted order ready for pickup

Frontend: Status change button/interface

Backend: Order status update, delivery service notification

Checkout blocked if dish becomes unavailable

Frontend: Real-time basket validation, error display

Backend: Stock/publish status checking, real-time updates

Payment during checkout

Frontend: Payment UI integration, redirect handling

Backend: Payment provider API integration, transaction verification

Confirmation with tracking link

Frontend: Confirmation page display

Backend: Order creation, tracking token generation, email sending
