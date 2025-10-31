# Keep Dishes Going — Backend

## Challenges & Accomplishments

### Challenges
- Designing robust domain logic for draft and publish states without data conflicts.
- Implementing automatic declines, scheduled updates, and stock management with consistent transactional integrity.
- Integrating asynchronous behavior for KDG’s message-based communication with the delivery service.

### Accomplishments
- Built a reliable and modular backend supporting owners, customers, and KDG workflows.
- Successfully implemented advanced business logic such as scheduled publishing, automatic order declines, and multi-role access.
- Ensured data consistency across restaurant, dish, and order entities.

---


## ✅ Finished Features

- [x] Owner signup/sign-in and one-restaurant-per-owner rule
- [x] Restaurant creation and management
- [x] Dish creation/editing/publishing/unpublishing
- [x] Apply pending dish changes in bulk
- [x] Schedule publishes/unpublishes
- [x] Mark dishes in/out of stock
- [x] Set and control restaurant opening hours
- [x] Accept/reject orders (with backend reason support)
- [x] Auto-decline orders after 5 minutes
- [x] Mark accepted orders as ready for pickup
- [x] Customer browsing, filtering, and sorting logic
- [x] Delivery time estimation
- [x] Enforce 10-dish limit for customers
- [x] Publish messages for delivery service (accepted & ready for pickup)
- [x] Guest ordering (no authentication required)

---

## ❌ Unfinished / Planned Features

- [ ] Integrate payment provider
- [ ] Implement order confirmation and tracking
- [ ] Consume delivery service messages (picked up, delivered, courier locations)
- [ ] Track order progress for customers
- [ ] Record and display restaurant price range evolution
- [ ] Add API for adjusting price range criteria  
