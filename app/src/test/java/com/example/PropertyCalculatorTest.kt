package com.example

import com.example.calculator.CalculatorSection
import com.example.calculator.PropertyCalculatorEngine
import com.example.calculator.PropertyCalculatorViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PropertyCalculatorTest {

    @Test
    fun initialState_hasAllCheckboxesEnabledAndPlraFee1000() {
        val vm = PropertyCalculatorViewModel()
        val state = vm.uiState.value

        assertTrue(state.sellerFilerChecked)
        assertTrue(state.sellerNonFilerChecked)
        assertTrue(state.purchaserFilerChecked)
        assertTrue(state.purchaserNonFilerChecked)
        assertEquals(0.0, state.propertyValue, 0.001)
        assertEquals(0.0, state.sellerTotalFiler, 0.001)
        assertEquals(0.0, state.sellerTotalNonFiler, 0.001)
        assertEquals(1000.0, state.purchaserTotalFiler, 0.001)
        assertEquals(1000.0, state.purchaserTotalNonFiler, 0.001)
    }

    @Test
    fun calculations_matchExactTaxRatesAndManualCharges() {
        val vm = PropertyCalculatorViewModel()
        vm.onClientNameChanged("Ahmad Khan")
        vm.onMauzaChanged("G-11/4")
        vm.onDcRateChanged("1000000")
        vm.onMarlaChanged("5")

        // Property Value = 5,000,000
        var state = vm.uiState.value
        assertEquals(5_000_000.0, state.propertyValue, 0.001)
        assertEquals("PKR 5,000,000", PropertyCalculatorEngine.formatPkr(state.propertyValue))

        // Seller Gain Tax: 2.75% Filer = 137,500; 11.5% Non-Filer = 575,000
        assertEquals(137_500.0, state.sellerGainFiler, 0.001)
        assertEquals(575_000.0, state.sellerGainNonFiler, 0.001)

        // Purchaser: Stamp Duty 1% = 50,000; Reg = 1,000; Adv Tax 1.25% = 62,500 / 10.5% = 525,000
        assertEquals(50_000.0, state.stampDutyFiler, 0.001)
        assertEquals(50_000.0, state.stampDutyNonFiler, 0.001)
        assertEquals(1_000.0, state.registrationFeeFiler, 0.001)
        assertEquals(62_500.0, state.advanceTaxFiler, 0.001)
        assertEquals(525_000.0, state.advanceTaxNonFiler, 0.001)

        // Manual charges
        vm.onFardFilerChanged("1500")
        vm.onFardNonFilerChanged("2000")
        vm.onAppFilerChanged("500")
        vm.onVeriNonFilerChanged("1000")
        vm.onInteqalFilerChanged("3000")
        vm.onSvcFilerChanged("5000")
        vm.onSvcNonFilerChanged("5000")

        state = vm.uiState.value
        assertEquals(137_500.0 + 1_500.0 + 500.0, state.sellerTotalFiler, 0.001)
        assertEquals(575_000.0 + 2_000.0 + 1_000.0, state.sellerTotalNonFiler, 0.001)
        assertEquals(50_000.0 + 1_000.0 + 62_500.0 + 3_000.0 + 5_000.0, state.purchaserTotalFiler, 0.001)
        assertEquals(50_000.0 + 1_000.0 + 525_000.0 + 5_000.0, state.purchaserTotalNonFiler, 0.001)
    }

    @Test
    fun uncheckingColumn_zeroesComputedAndManualContributionsWithoutErasingInputs() {
        val vm = PropertyCalculatorViewModel()
        vm.onDcRateChanged("1000000")
        vm.onMarlaChanged("2")
        vm.onFardFilerChanged("1000")
        vm.onInteqalNonFilerChanged("2500")

        vm.onSellerFilerToggled(false)
        vm.onPurchaserNonFilerToggled(false)

        var state = vm.uiState.value
        assertFalse(state.sellerFilerChecked)
        assertEquals(0.0, state.sellerGainFiler, 0.001)
        assertEquals(0.0, state.sellerTotalFiler, 0.001)
        assertEquals("1000", state.fardFilerInput)

        assertFalse(state.purchaserNonFilerChecked)
        assertEquals(0.0, state.stampDutyNonFiler, 0.001)
        assertEquals(0.0, state.registrationFeeNonFiler, 0.001)
        assertEquals(0.0, state.advanceTaxNonFiler, 0.001)
        assertEquals(0.0, state.purchaserTotalNonFiler, 0.001)

        // Re-enable restores exact values
        vm.onSellerFilerToggled(true)
        state = vm.uiState.value
        assertEquals(55_000.0, state.sellerGainFiler, 0.001)
        assertEquals(56_000.0, state.sellerTotalFiler, 0.001)
    }

    @Test
    fun sanitizeDecimalInput_allowsOnlyDigitsAndSingleDot() {
        assertEquals("1234.56", PropertyCalculatorEngine.sanitizeDecimalInput("1,2a3b4.5.6"))
        assertEquals("0.25", PropertyCalculatorEngine.sanitizeDecimalInput("0..25"))
    }

    @Test
    fun resetAll_clearsInputsAndRestoresCheckboxesPreservingActiveTab() {
        val vm = PropertyCalculatorViewModel()
        vm.selectSection(CalculatorSection.SUMMARY)
        vm.onClientNameChanged("Test")
        vm.onDcRateChanged("500000")
        vm.onMarlaChanged("4.5")
        vm.onSellerFilerToggled(false)
        vm.onPurchaserNonFilerToggled(false)

        vm.resetAll()
        val state = vm.uiState.value

        assertEquals(CalculatorSection.SUMMARY, state.activeSection)
        assertEquals("", state.clientName)
        assertEquals("", state.dcRateInput)
        assertEquals("", state.marlaInput)
        assertTrue(state.sellerFilerChecked)
        assertTrue(state.sellerNonFilerChecked)
        assertTrue(state.purchaserFilerChecked)
        assertTrue(state.purchaserNonFilerChecked)
        assertEquals(0.0, state.propertyValue, 0.001)
        assertEquals(1000.0, state.purchaserTotalFiler, 0.001)
    }

    @Test
    fun shareSummaryText_containsClientAndTotals() {
        val vm = PropertyCalculatorViewModel()
        vm.onClientNameChanged("Tariq Mahmood")
        vm.onMauzaChanged("Golra")
        vm.onDcRateChanged("1000000")
        vm.onMarlaChanged("1")

        val text = vm.buildShareText()
        assertTrue(text.contains("Abbasi Legal Drafting"))
        assertTrue(text.contains("Tariq Mahmood"))
        assertTrue(text.contains("Golra"))
        assertTrue(text.contains("PKR 1,000,000"))
        assertTrue(text.contains("27,500"))
        assertTrue(text.contains("115,000"))
    }
}
