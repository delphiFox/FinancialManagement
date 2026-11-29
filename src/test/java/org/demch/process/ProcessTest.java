package org.demch.process;

import org.demch.exception.OperationException;
import org.demch.report.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProcessTest {
    @Test
    void validateAndReturnNameAndSum_categoryBlank() {
        assertThrows(OperationException.class, () -> Process.validateAndReturnNameAndSum("    111"));
    }

    @Test
    void validateAndReturnNameAndSum_sumZero() {
        assertThrows(OperationException.class, () -> Process.validateAndReturnNameAndSum("Категория -1"));
    }

    @Test
    void validateAndReturnNameAndSum_ok() throws OperationException {
        Object[] r = Process.validateAndReturnNameAndSum("Категория 200");
        assertEquals("Категория", r[0]);
        assertEquals(200.0, r[1]);
    }

    @Test
    void validateAndReturnReportType_1() throws OperationException {
        Report r = Process.validateAndReturnReportType("1");
        assertInstanceOf(BalanceReport.class, r);
    }

    @Test
    void validateAndReturnReportType_failDate() {
        assertThrows(OperationException.class, () -> Process.validateAndReturnReportType("1 33.33.3333"));
    }

    @Test
    void validateAndReturnReportType_2() throws OperationException {
        Report r = Process.validateAndReturnReportType("2");
        assertInstanceOf(ExpenseCategoryReport.class, r);
    }

    @Test
    void validateAndReturnReportType_3() throws OperationException {
        Report r = Process.validateAndReturnReportType("3");
        assertInstanceOf(SummaryCategoryReport.class, r);
    }

    @Test
    void validateAndReturnReportType_4() throws OperationException {
        Report r = Process.validateAndReturnReportType("4");
        assertInstanceOf(ExportReport.class, r);
    }

    @Test
    void validateAndReturnReportType_category() throws OperationException {
        Report r = Process.validateAndReturnReportType("Развлечения");
        assertInstanceOf(ExpenseByCategoryReport.class, r);
    }
}