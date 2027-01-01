package com.madbyf.sis.axon.audit.history;

/** Query for the audit history read model of one aggregate. */
public record AuditHistoryQuery(String aggregateIdentifier, int page, int size) {}
