package com.routrix.model.validation;

public final class RegexPatterns {

    private RegexPatterns() {
    }

    /** 10-digit Indian mobile number, starting 6-9. */
    public static final String INDIAN_MOBILE = "^[6-9]\\d{9}$";

    /** Standard 15-character GSTIN format. */
    public static final String GSTIN =
            "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}Z[0-9A-Z]{1}$";

    /** Indian vehicle registration number, e.g. TS15UC2297. */
    public static final String VEHICLE_REG_NO = "^[A-Z]{2}[0-9]{1,2}[A-Z]{1,3}[0-9]{4}$";

    /** Driving licence number — state code + digits (loose format). */
    public static final String DRIVING_LICENSE = "^[A-Z]{2}[0-9]{2}[0-9]{4,11}$";
}



/**
*TODO — business-rule checks moved to the service layer
*The three cross-field rules below are not implemented as custom Bean Validation annotations here (no @ValidTripAssignment, @ValidDateRange, @RequiresTripOrCustomer). They're simple if checks — add them inside the relevant service method when you build it, before calling save():
*Trip — exactly one of vehicle / truck must be set, matching ownershipType (OWN → vehicle only, NETWORK → truck only). Add this check in TripService.createTrip() / updateTrip().
*Invoice — billingPeriodEnd must not be before billingPeriodStart. Add this check in InvoiceService.createInvoice().
*TripChargeItem — must reference a trip, a customer, or both, never neither. Add this check in TripChargeItemService (or wherever charge lines get created).
*Throw a plain exception (e.g. IllegalArgumentException, or a custom BusinessRuleException if you add one later) on failure — no annotation framework needed for now. Revisit the annotation approach only if the same rule ends up duplicated across more than one service/entry point.
 */