package com.example.calculator

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToLong

enum class CalculatorSection {
    ALL,
    SELLER,
    PURCHASER,
    SUMMARY,
}

data class PropertyCalculatorUiState(
    val activeSection: CalculatorSection = CalculatorSection.ALL,
    // Property Information
    val clientName: String = "",
    val mauza: String = "",
    val dcRateInput: String = "",
    val marlaInput: String = "",
    // Seller Tax toggles & manual inputs
    val sellerFilerChecked: Boolean = true,
    val sellerNonFilerChecked: Boolean = true,
    val fardFilerInput: String = "",
    val fardNonFilerInput: String = "",
    val appFilerInput: String = "",
    val appNonFilerInput: String = "",
    val veriFilerInput: String = "",
    val veriNonFilerInput: String = "",
    // Purchaser Charges toggles & manual inputs
    val purchaserFilerChecked: Boolean = true,
    val purchaserNonFilerChecked: Boolean = true,
    val inteqalFilerInput: String = "",
    val inteqalNonFilerInput: String = "",
    val svcFilerInput: String = "",
    val svcNonFilerInput: String = "",
    // Computed values
    val propertyValue: Double = 0.0,
    val sellerGainFiler: Double = 0.0,
    val sellerGainNonFiler: Double = 0.0,
    val sellerTotalFiler: Double = 0.0,
    val sellerTotalNonFiler: Double = 0.0,
    val stampDutyFiler: Double = 0.0,
    val stampDutyNonFiler: Double = 0.0,
    val registrationFeeFiler: Double = 1000.0,
    val registrationFeeNonFiler: Double = 1000.0,
    val advanceTaxFiler: Double = 0.0,
    val advanceTaxNonFiler: Double = 0.0,
    val purchaserTotalFiler: Double = 1000.0,
    val purchaserTotalNonFiler: Double = 1000.0,
) {
    val combinedFilerTotal: Double
        get() = sellerTotalFiler + purchaserTotalFiler

    val combinedNonFilerTotal: Double
        get() = sellerTotalNonFiler + purchaserTotalNonFiler
}

object PropertyCalculatorEngine {
    const val SELLER_GAIN_TAX_FILER_RATE = 0.0275
    const val SELLER_GAIN_TAX_NON_FILER_RATE = 0.115
    const val STAMP_DUTY_RATE = 0.01
    const val REGISTRATION_PLRA_FEE = 1000.0
    const val PURCHASER_ADVANCE_TAX_FILER_RATE = 0.0125
    const val PURCHASER_ADVANCE_TAX_NON_FILER_RATE = 0.105

    private val integerFormatter: DecimalFormat
        get() = DecimalFormat("#,##0", DecimalFormatSymbols(Locale.US))

    fun sanitizeDecimalInput(raw: String): String {
        val cleaned = StringBuilder()
        var hasDecimalPoint = false
        for (ch in raw) {
            when {
                ch.isDigit() -> cleaned.append(ch)
                ch == '.' && !hasDecimalPoint -> {
                    hasDecimalPoint = true
                    cleaned.append(ch)
                }
            }
        }
        return cleaned.toString()
    }

    fun parseAmount(input: String): Double {
        val normalized = input.replace(",", "").trim()
        if (normalized.isEmpty()) return 0.0
        val parsed = normalized.toDoubleOrNull() ?: return 0.0
        return if (parsed.isFinite() && parsed >= 0.0) parsed else 0.0
    }

    fun formatAmount(amount: Double): String {
        if (!amount.isFinite() || abs(amount) < 1e-9) return "0"
        val rounded = amount.roundToLong()
        return if (rounded == 0L) "0" else integerFormatter.format(rounded)
    }

    fun formatPkr(amount: Double): String {
        return if (amount > 0.0) "PKR ${formatAmount(amount)}" else "PKR 0"
    }

    fun recalculate(state: PropertyCalculatorUiState): PropertyCalculatorUiState {
        val dcRate = parseAmount(state.dcRateInput)
        val marla = parseAmount(state.marlaInput)
        val propVal = dcRate * marla

        // Seller
        val gainFiler = if (state.sellerFilerChecked) propVal * SELLER_GAIN_TAX_FILER_RATE else 0.0
        val gainNonFiler = if (state.sellerNonFilerChecked) propVal * SELLER_GAIN_TAX_NON_FILER_RATE else 0.0

        val fardF = if (state.sellerFilerChecked) parseAmount(state.fardFilerInput) else 0.0
        val fardNF = if (state.sellerNonFilerChecked) parseAmount(state.fardNonFilerInput) else 0.0
        val appF = if (state.sellerFilerChecked) parseAmount(state.appFilerInput) else 0.0
        val appNF = if (state.sellerNonFilerChecked) parseAmount(state.appNonFilerInput) else 0.0
        val veriF = if (state.sellerFilerChecked) parseAmount(state.veriFilerInput) else 0.0
        val veriNF = if (state.sellerNonFilerChecked) parseAmount(state.veriNonFilerInput) else 0.0

        val sellerTotF = gainFiler + fardF + appF + veriF
        val sellerTotNF = gainNonFiler + fardNF + appNF + veriNF

        // Purchaser
        val stampBase = propVal * STAMP_DUTY_RATE
        val stampF = if (state.purchaserFilerChecked) stampBase else 0.0
        val stampNF = if (state.purchaserNonFilerChecked) stampBase else 0.0

        val regF = if (state.purchaserFilerChecked) REGISTRATION_PLRA_FEE else 0.0
        val regNF = if (state.purchaserNonFilerChecked) REGISTRATION_PLRA_FEE else 0.0

        val advF = if (state.purchaserFilerChecked) propVal * PURCHASER_ADVANCE_TAX_FILER_RATE else 0.0
        val advNF = if (state.purchaserNonFilerChecked) propVal * PURCHASER_ADVANCE_TAX_NON_FILER_RATE else 0.0

        val inteqalF = if (state.purchaserFilerChecked) parseAmount(state.inteqalFilerInput) else 0.0
        val inteqalNF = if (state.purchaserNonFilerChecked) parseAmount(state.inteqalNonFilerInput) else 0.0
        val svcF = if (state.purchaserFilerChecked) parseAmount(state.svcFilerInput) else 0.0
        val svcNF = if (state.purchaserNonFilerChecked) parseAmount(state.svcNonFilerInput) else 0.0

        val purTotF = stampF + regF + advF + inteqalF + svcF
        val purTotNF = stampNF + regNF + advNF + inteqalNF + svcNF

        return state.copy(
            propertyValue = propVal,
            sellerGainFiler = gainFiler,
            sellerGainNonFiler = gainNonFiler,
            sellerTotalFiler = sellerTotF,
            sellerTotalNonFiler = sellerTotNF,
            stampDutyFiler = stampF,
            stampDutyNonFiler = stampNF,
            registrationFeeFiler = regF,
            registrationFeeNonFiler = regNF,
            advanceTaxFiler = advF,
            advanceTaxNonFiler = advNF,
            purchaserTotalFiler = purTotF,
            purchaserTotalNonFiler = purTotNF,
        )
    }

    fun buildShareSummaryText(state: PropertyCalculatorUiState): String {
        val client = state.clientName.trim().ifEmpty { "—" }
        val mauza = state.mauza.trim().ifEmpty { "—" }
        val dcRateDisplay = if (state.dcRateInput.isBlank()) "0" else formatAmount(parseAmount(state.dcRateInput))
        val marlaDisplay = state.marlaInput.trim().ifEmpty { "0" }

        val sellerGainF = if (state.sellerFilerChecked) formatAmount(state.sellerGainFiler) else "—"
        val sellerGainNF = if (state.sellerNonFilerChecked) formatAmount(state.sellerGainNonFiler) else "—"

        val fardF = if (state.sellerFilerChecked) formatAmount(parseAmount(state.fardFilerInput)) else "0"
        val fardNF = if (state.sellerNonFilerChecked) formatAmount(parseAmount(state.fardNonFilerInput)) else "0"
        val appF = if (state.sellerFilerChecked) formatAmount(parseAmount(state.appFilerInput)) else "0"
        val appNF = if (state.sellerNonFilerChecked) formatAmount(parseAmount(state.appNonFilerInput)) else "0"
        val veriF = if (state.sellerFilerChecked) formatAmount(parseAmount(state.veriFilerInput)) else "0"
        val veriNF = if (state.sellerNonFilerChecked) formatAmount(parseAmount(state.veriNonFilerInput)) else "0"

        val inteqalF = if (state.purchaserFilerChecked) formatAmount(parseAmount(state.inteqalFilerInput)) else "0"
        val inteqalNF = if (state.purchaserNonFilerChecked) formatAmount(parseAmount(state.inteqalNonFilerInput)) else "0"
        val svcF = if (state.purchaserFilerChecked) formatAmount(parseAmount(state.svcFilerInput)) else "0"
        val svcNF = if (state.purchaserNonFilerChecked) formatAmount(parseAmount(state.svcNonFilerInput)) else "0"

        return buildString {
            appendLine("*ALD Property Calculator*")
            appendLine("*Abbasi Legal Drafting — Printing Press & Stamp*")
            appendLine("Khalid Hussain Abbasi | 0315-5161503 | 0311-1199901")
            appendLine("Gondal Plaza, Near SLS School, Sector G-11/4, Islamabad")
            appendLine()
            appendLine("*Property Information*")
            appendLine("Client: $client")
            appendLine("Mauza / Village: $mauza")
            appendLine("DC Rate: PKR $dcRateDisplay")
            appendLine("Marla: $marlaDisplay")
            appendLine("Total Property Value: ${formatPkr(state.propertyValue)}")
            appendLine()
            appendLine("*Seller Tax (Filer / Non-Filer)*")
            appendLine("• Gain Tax: $sellerGainF / $sellerGainNF")
            appendLine("• Fard Charges: $fardF / $fardNF")
            appendLine("• Application Charges: $appF / $appNF")
            appendLine("• Verification Charges: $veriF / $veriNF")
            appendLine("*Seller Total (Filer):* PKR ${formatAmount(state.sellerTotalFiler)}")
            appendLine("*Seller Total (Non-Filer):* PKR ${formatAmount(state.sellerTotalNonFiler)}")
            appendLine()
            appendLine("*Purchaser Charges (Filer / Non-Filer)*")
            appendLine("• Stamp Duty (1%): ${formatAmount(state.stampDutyFiler)} / ${formatAmount(state.stampDutyNonFiler)}")
            appendLine("• Registration/PLRA Fee: ${formatAmount(state.registrationFeeFiler)} / ${formatAmount(state.registrationFeeNonFiler)}")
            appendLine("• Advance Tax: ${formatAmount(state.advanceTaxFiler)} / ${formatAmount(state.advanceTaxNonFiler)}")
            appendLine("• Inteqal Fee: $inteqalF / $inteqalNF")
            appendLine("• Services Charges: $svcF / $svcNF")
            appendLine("*Purchaser Total (Filer):* PKR ${formatAmount(state.purchaserTotalFiler)}")
            append("*Purchaser Total (Non-Filer):* PKR ${formatAmount(state.purchaserTotalNonFiler)}")
        }
    }

    fun buildPrintableHtml(state: PropertyCalculatorUiState): String {
        val client = escapeHtml(state.clientName.trim().ifEmpty { "—" })
        val mauza = escapeHtml(state.mauza.trim().ifEmpty { "—" })
        val dcRate = escapeHtml(state.dcRateInput.trim().ifEmpty { "0" })
        val marla = escapeHtml(state.marlaInput.trim().ifEmpty { "0" })
        val propVal = escapeHtml(formatPkr(state.propertyValue))

        val sfGain = if (state.sellerFilerChecked) formatAmount(state.sellerGainFiler) else "—"
        val snfGain = if (state.sellerNonFilerChecked) formatAmount(state.sellerGainNonFiler) else "—"

        val fardF = escapeHtml(state.fardFilerInput.ifBlank { "0" })
        val fardNF = escapeHtml(state.fardNonFilerInput.ifBlank { "0" })
        val appF = escapeHtml(state.appFilerInput.ifBlank { "0" })
        val appNF = escapeHtml(state.appNonFilerInput.ifBlank { "0" })
        val veriF = escapeHtml(state.veriFilerInput.ifBlank { "0" })
        val veriNF = escapeHtml(state.veriNonFilerInput.ifBlank { "0" })

        val inteqalF = escapeHtml(state.inteqalFilerInput.ifBlank { "0" })
        val inteqalNF = escapeHtml(state.inteqalNonFilerInput.ifBlank { "0" })
        val svcF = escapeHtml(state.svcFilerInput.ifBlank { "0" })
        val svcNF = escapeHtml(state.svcNonFilerInput.ifBlank { "0" })

        return """
            <!DOCTYPE html>
            <html>
            <head>
              <meta charset="UTF-8" />
              <title>ALD Property Calculator</title>
              <style>
                body { font-family: Arial, sans-serif; margin: 16px; color: #1a1a1a; }
                .export-header { display:flex; align-items:center; justify-content:space-between; background:#1a5c2a; padding:12px 14px; border-radius:4px 4px 0 0; }
                .export-title { color:white; font-size:15px; font-weight:900; text-transform:uppercase; }
                .export-sub { color:#c8e6c9; font-size:11px; margin-top:2px; }
                .export-contact { color:#c8e6c9; font-size:11px; font-weight:700; text-align:right; }
                .exp-tbl { width:100%; border-collapse:collapse; margin-top:8px; font-size:12px; }
                .exp-tbl td, .exp-tbl th { border:1px solid #a5d6a7; padding:6px 8px; }
                .exp-tbl th { background:#2d6a35; color:white; text-align:center; }
                .exp-sec { background:#2d6a35; color:white; font-weight:700; }
                .exp-row-label { background:#f1f8e9; font-weight:600; color:#2d6a35; }
                .exp-val { text-align:right; font-weight:600; }
                .exp-total td { background:#c8e6c9; font-weight:800; color:#1a5c2a; }
                .exp-footer { background:#1b5e20; color:#f9a825; padding:8px 10px; font-size:10px; text-align:center; border-radius:0 0 4px 4px; margin-top:8px; }
              </style>
            </head>
            <body>
              <div class="export-header">
                <div>
                  <div class="export-title">ABBASI LEGAL DRAFTING — PRINTING PRESS &amp; STAMP</div>
                  <div class="export-sub">Khalid Hussain Abbasi</div>
                </div>
                <div class="export-contact">0315-5161503<br/>0311-1199901</div>
              </div>
              <table class="exp-tbl">
                <tr><th style="width:40%">Item</th><th style="width:30%">Filer</th><th style="width:30%">Non-Filer</th></tr>
                <tr><td class="exp-row-label">Client Name</td><td class="exp-val" colspan="2">$client</td></tr>
                <tr><td class="exp-row-label">Mauza / Village</td><td class="exp-val" colspan="2">$mauza</td></tr>
                <tr><td class="exp-row-label">DC Rate</td><td class="exp-val" colspan="2">PKR $dcRate</td></tr>
                <tr><td class="exp-row-label">Total Marla</td><td class="exp-val" colspan="2">$marla Marla</td></tr>
                <tr><td class="exp-row-label">Total Property Value</td><td class="exp-val" colspan="2">$propVal</td></tr>
                <tr><td class="exp-sec" colspan="3">SELLER TAX</td></tr>
                <tr><td class="exp-row-label">Gain Tax</td><td class="exp-val">$sfGain</td><td class="exp-val">$snfGain</td></tr>
                <tr><td class="exp-row-label">Fard Charges</td><td class="exp-val">$fardF</td><td class="exp-val">$fardNF</td></tr>
                <tr><td class="exp-row-label">Application Charges</td><td class="exp-val">$appF</td><td class="exp-val">$appNF</td></tr>
                <tr><td class="exp-row-label">Verification Charges</td><td class="exp-val">$veriF</td><td class="exp-val">$veriNF</td></tr>
                <tr class="exp-total"><td>Seller Total</td><td class="exp-val">${formatAmount(state.sellerTotalFiler)}</td><td class="exp-val">${formatAmount(state.sellerTotalNonFiler)}</td></tr>
                <tr><td class="exp-sec" colspan="3">PURCHASER CHARGES</td></tr>
                <tr><td class="exp-row-label">Stamp Duty (1%)</td><td class="exp-val">${formatAmount(state.stampDutyFiler)}</td><td class="exp-val">${formatAmount(state.stampDutyNonFiler)}</td></tr>
                <tr><td class="exp-row-label">Registration/PLRA Fee</td><td class="exp-val">${formatAmount(state.registrationFeeFiler)}</td><td class="exp-val">${formatAmount(state.registrationFeeNonFiler)}</td></tr>
                <tr><td class="exp-row-label">Advance Tax</td><td class="exp-val">${formatAmount(state.advanceTaxFiler)}</td><td class="exp-val">${formatAmount(state.advanceTaxNonFiler)}</td></tr>
                <tr><td class="exp-row-label">Inteqal Fee</td><td class="exp-val">$inteqalF</td><td class="exp-val">$inteqalNF</td></tr>
                <tr><td class="exp-row-label">Services Charges</td><td class="exp-val">$svcF</td><td class="exp-val">$svcNF</td></tr>
                <tr class="exp-total"><td>Purchaser Total</td><td class="exp-val">${formatAmount(state.purchaserTotalFiler)}</td><td class="exp-val">${formatAmount(state.purchaserTotalNonFiler)}</td></tr>
              </table>
              <div class="exp-footer">ALD Property Calculator · Gondal Plaza, Near SLS School, Sector G-11/4, Islamabad</div>
            </body>
            </html>
        """.trimIndent()
    }

    private fun escapeHtml(text: String): String {
        return text
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;")
    }
}
