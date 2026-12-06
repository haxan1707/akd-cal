package com.example.calculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PropertyCalculatorViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PropertyCalculatorEngine.recalculate(PropertyCalculatorUiState()))
    val uiState: StateFlow<PropertyCalculatorUiState> = _uiState.asStateFlow()

    fun selectSection(section: CalculatorSection) {
        _uiState.update { it.copy(activeSection = section) }
    }

    fun onClientNameChanged(value: String) {
        _uiState.update { it.copy(clientName = value) }
    }

    fun onMauzaChanged(value: String) {
        _uiState.update { it.copy(mauza = value) }
    }

    fun onDcRateChanged(value: String) {
        updateRecalculated { it.copy(dcRateInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onMarlaChanged(value: String) {
        updateRecalculated { it.copy(marlaInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onSellerFilerToggled(checked: Boolean) {
        updateRecalculated { it.copy(sellerFilerChecked = checked) }
    }

    fun onSellerNonFilerToggled(checked: Boolean) {
        updateRecalculated { it.copy(sellerNonFilerChecked = checked) }
    }

    fun onFardFilerChanged(value: String) {
        updateRecalculated { it.copy(fardFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onFardNonFilerChanged(value: String) {
        updateRecalculated { it.copy(fardNonFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onAppFilerChanged(value: String) {
        updateRecalculated { it.copy(appFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onAppNonFilerChanged(value: String) {
        updateRecalculated { it.copy(appNonFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onVeriFilerChanged(value: String) {
        updateRecalculated { it.copy(veriFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onVeriNonFilerChanged(value: String) {
        updateRecalculated { it.copy(veriNonFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onPurchaserFilerToggled(checked: Boolean) {
        updateRecalculated { it.copy(purchaserFilerChecked = checked) }
    }

    fun onPurchaserNonFilerToggled(checked: Boolean) {
        updateRecalculated { it.copy(purchaserNonFilerChecked = checked) }
    }

    fun onInteqalFilerChanged(value: String) {
        updateRecalculated { it.copy(inteqalFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onInteqalNonFilerChanged(value: String) {
        updateRecalculated { it.copy(inteqalNonFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onSvcFilerChanged(value: String) {
        updateRecalculated { it.copy(svcFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun onSvcNonFilerChanged(value: String) {
        updateRecalculated { it.copy(svcNonFilerInput = PropertyCalculatorEngine.sanitizeDecimalInput(value)) }
    }

    fun resetAll() {
        _uiState.update { current ->
            PropertyCalculatorEngine.recalculate(
                PropertyCalculatorUiState(activeSection = current.activeSection)
            )
        }
    }

    fun buildShareText(): String = PropertyCalculatorEngine.buildShareSummaryText(_uiState.value)

    fun buildPrintableHtml(): String = PropertyCalculatorEngine.buildPrintableHtml(_uiState.value)

    private inline fun updateRecalculated(transform: (PropertyCalculatorUiState) -> PropertyCalculatorUiState) {
        _uiState.update { current -> PropertyCalculatorEngine.recalculate(transform(current)) }
    }
}
