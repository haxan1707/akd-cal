package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.calculator.PropertyCalculatorEngine
import com.example.calculator.PropertyCalculatorUiState
import com.example.ui.theme.LocalAldColors
import com.example.ui.theme.NumericFigureStyle

@Composable
fun AldTopHeader(
    onDialPhone: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val aldColors = LocalAldColors.current
    val gradient = Brush.linearGradient(
        colors = listOf(
            aldColors.headerGradientStart,
            aldColors.headerGradientMid,
            aldColors.headerGradientEnd,
        ),
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(gradient)
            .padding(horizontal = 12.dp, vertical = 10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface)
                    .border(2.5.dp, aldColors.cardBorder, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ald_logo),
                    contentDescription = stringResource(R.string.logo_content_description),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape),
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(R.string.brand_title_line1),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp,
                        lineHeight = 18.sp,
                    ),
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = stringResource(R.string.brand_title_line2),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 13.sp,
                        lineHeight = 16.sp,
                    ),
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = stringResource(R.string.brand_subtitle_urdu),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 11.sp,
                        lineHeight = 15.sp,
                    ),
                    color = aldColors.subtitleGreen,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(1.dp),
            ) {
                Text(
                    text = stringResource(R.string.contact_person_name),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 10.sp,
                    ),
                    color = aldColors.subtitleGreen,
                    maxLines = 1,
                )
                PhoneLinkBadge(
                    phone = stringResource(R.string.contact_phone_primary),
                    testTag = "call_primary_button",
                    onClick = { onDialPhone("03155161503") },
                )
                PhoneLinkBadge(
                    phone = stringResource(R.string.contact_phone_secondary),
                    testTag = "call_secondary_button",
                    onClick = { onDialPhone("03111199901") },
                )
            }
        }
    }
}

@Composable
private fun PhoneLinkBadge(
    phone: String,
    testTag: String,
    onClick: () -> Unit,
) {
    val cd = stringResource(R.string.dial_phone_content_description, phone)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp, vertical = 2.dp)
            .testTag(testTag)
            .semantics { contentDescription = cd },
    ) {
        Icon(
            imageVector = Icons.Filled.Call,
            contentDescription = null,
            tint = LocalAldColors.current.subtitleGreen,
            modifier = Modifier.size(11.dp),
        )
        Text(
            text = phone,
            style = NumericFigureStyle.copy(
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
            ),
            color = Color.White,
        )
    }
}

@Composable
fun PropertyInfoCard(
    uiState: PropertyCalculatorUiState,
    onClientNameChanged: (String) -> Unit,
    onMauzaChanged: (String) -> Unit,
    onDcRateChanged: (String) -> Unit,
    onMarlaChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val aldColors = LocalAldColors.current
    val focusManager = LocalFocusManager.current

    AldTableCard(modifier = modifier) {
        // Header Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(aldColors.subHeaderBg)
                .padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = Icons.Filled.Home,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = stringResource(R.string.section_property_info),
                style = MaterialTheme.typography.titleSmall.copy(fontSize = 14.sp),
                color = Color.White,
            )
        }

        TableDivider()

        // Client Name
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            TableLabelCell(
                text = stringResource(R.string.label_client_name),
                modifier = Modifier.weight(0.34f).fillMaxHeight(),
            )
            VerticalCellDivider()
            TableInputCell(
                value = uiState.clientName,
                onValueChange = onClientNameChanged,
                placeholder = stringResource(R.string.hint_client_name),
                textAlign = TextAlign.Start,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Next,
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) },
                ),
                testTag = "client_name_input",
                modifier = Modifier.weight(0.66f).fillMaxHeight(),
            )
        }

        TableDivider()

        // Mauza / Village
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            TableLabelCell(
                text = stringResource(R.string.label_mauza),
                modifier = Modifier.weight(0.34f).fillMaxHeight(),
            )
            VerticalCellDivider()
            TableInputCell(
                value = uiState.mauza,
                onValueChange = onMauzaChanged,
                placeholder = stringResource(R.string.hint_mauza),
                textAlign = TextAlign.Start,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Next,
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) },
                ),
                testTag = "mauza_input",
                modifier = Modifier.weight(0.66f).fillMaxHeight(),
            )
        }

        TableDivider()

        // DC Rate & Marla
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            TableLabelCell(
                text = stringResource(R.string.label_dc_rate),
                modifier = Modifier.weight(0.28f).fillMaxHeight(),
            )
            VerticalCellDivider()
            TableInputCell(
                value = uiState.dcRateInput,
                onValueChange = onDcRateChanged,
                placeholder = stringResource(R.string.hint_zero),
                textAlign = TextAlign.End,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Next,
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Right) },
                ),
                testTag = "dc_rate_input",
                modifier = Modifier.weight(0.30f).fillMaxHeight(),
            )
            VerticalCellDivider()
            TableLabelCell(
                text = stringResource(R.string.label_marla),
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(0.18f).fillMaxHeight(),
            )
            VerticalCellDivider()
            TableInputCell(
                value = uiState.marlaInput,
                onValueChange = onMarlaChanged,
                placeholder = stringResource(R.string.hint_zero),
                textAlign = TextAlign.End,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Next,
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) },
                ),
                testTag = "marla_input",
                modifier = Modifier.weight(0.24f).fillMaxHeight(),
            )
        }

        TableDivider()

        // Total Value
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            TableLabelCell(
                text = stringResource(R.string.label_total_value),
                modifier = Modifier.weight(0.34f).fillMaxHeight(),
            )
            VerticalCellDivider()
            Box(
                modifier = Modifier
                    .weight(0.66f)
                    .fillMaxHeight()
                    .background(aldColors.yellowInputBg)
                    .padding(horizontal = 10.dp, vertical = 12.dp)
                    .testTag("property_value_display"),
                contentAlignment = Alignment.CenterEnd,
            ) {
                Text(
                    text = PropertyCalculatorEngine.formatPkr(uiState.propertyValue),
                    style = NumericFigureStyle.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                    ),
                    color = aldColors.inputText,
                    textAlign = TextAlign.End,
                )
            }
        }
    }
}

@Composable
fun SellerTaxCard(
    uiState: PropertyCalculatorUiState,
    onSellerFilerToggled: (Boolean) -> Unit,
    onSellerNonFilerToggled: (Boolean) -> Unit,
    onFardFilerChanged: (String) -> Unit,
    onFardNonFilerChanged: (String) -> Unit,
    onAppFilerChanged: (String) -> Unit,
    onAppNonFilerChanged: (String) -> Unit,
    onVeriFilerChanged: (String) -> Unit,
    onVeriNonFilerChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val aldColors = LocalAldColors.current

    AldTableCard(modifier = modifier) {
        SectionBannerHeader(title = stringResource(R.string.section_seller_tax))
        TableDivider()

        FilerNonFilerHeaderRow(
            filerChecked = uiState.sellerFilerChecked,
            nonFilerChecked = uiState.sellerNonFilerChecked,
            onFilerToggled = onSellerFilerToggled,
            onNonFilerToggled = onSellerNonFilerToggled,
            filerTestTag = "seller_filer_checkbox",
            nonFilerTestTag = "seller_non_filer_checkbox",
            filerContentDesc = stringResource(R.string.cd_toggle_seller_filer),
            nonFilerContentDesc = stringResource(R.string.cd_toggle_seller_non_filer),
        )
        TableDivider()

        // Gain Tax (Computed)
        DualComputedRow(
            label = stringResource(R.string.label_gain_tax),
            filerSubLabel = stringResource(R.string.rate_seller_gain_filer),
            nonFilerSubLabel = stringResource(R.string.rate_seller_gain_non_filer),
            filerValue = PropertyCalculatorEngine.formatAmount(uiState.sellerGainFiler),
            nonFilerValue = PropertyCalculatorEngine.formatAmount(uiState.sellerGainNonFiler),
            filerActive = uiState.sellerFilerChecked,
            nonFilerActive = uiState.sellerNonFilerChecked,
            filerTag = "seller_gain_filer_text",
            nonFilerTag = "seller_gain_non_filer_text",
        )
        TableDivider()

        // Fard Charges
        DualInputRow(
            label = stringResource(R.string.label_fard_charges),
            filerValue = uiState.fardFilerInput,
            nonFilerValue = uiState.fardNonFilerInput,
            onFilerChanged = onFardFilerChanged,
            onNonFilerChanged = onFardNonFilerChanged,
            filerActive = uiState.sellerFilerChecked,
            nonFilerActive = uiState.sellerNonFilerChecked,
            filerTag = "fard_filer_input",
            nonFilerTag = "fard_non_filer_input",
        )
        TableDivider()

        // Application Charges
        DualInputRow(
            label = stringResource(R.string.label_application_charges),
            filerValue = uiState.appFilerInput,
            nonFilerValue = uiState.appNonFilerInput,
            onFilerChanged = onAppFilerChanged,
            onNonFilerChanged = onAppNonFilerChanged,
            filerActive = uiState.sellerFilerChecked,
            nonFilerActive = uiState.sellerNonFilerChecked,
            filerTag = "app_filer_input",
            nonFilerTag = "app_non_filer_input",
        )
        TableDivider()

        // Verification Charges
        DualInputRow(
            label = stringResource(R.string.label_verification_charges),
            filerValue = uiState.veriFilerInput,
            nonFilerValue = uiState.veriNonFilerInput,
            onFilerChanged = onVeriFilerChanged,
            onNonFilerChanged = onVeriNonFilerChanged,
            filerActive = uiState.sellerFilerChecked,
            nonFilerActive = uiState.sellerNonFilerChecked,
            filerTag = "veri_filer_input",
            nonFilerTag = "veri_non_filer_input",
        )
        TableDivider()

        // Total Row
        DualTotalRow(
            label = stringResource(R.string.label_total),
            filerTotal = PropertyCalculatorEngine.formatAmount(uiState.sellerTotalFiler),
            nonFilerTotal = PropertyCalculatorEngine.formatAmount(uiState.sellerTotalNonFiler),
            filerTag = "seller_total_filer_text",
            nonFilerTag = "seller_total_non_filer_text",
        )
    }
}

@Composable
fun PurchaserChargesCard(
    uiState: PropertyCalculatorUiState,
    onPurchaserFilerToggled: (Boolean) -> Unit,
    onPurchaserNonFilerToggled: (Boolean) -> Unit,
    onInteqalFilerChanged: (String) -> Unit,
    onInteqalNonFilerChanged: (String) -> Unit,
    onSvcFilerChanged: (String) -> Unit,
    onSvcNonFilerChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    AldTableCard(modifier = modifier) {
        SectionBannerHeader(title = stringResource(R.string.section_purchaser_charges))
        TableDivider()

        FilerNonFilerHeaderRow(
            filerChecked = uiState.purchaserFilerChecked,
            nonFilerChecked = uiState.purchaserNonFilerChecked,
            onFilerToggled = onPurchaserFilerToggled,
            onNonFilerToggled = onPurchaserNonFilerToggled,
            filerTestTag = "purchaser_filer_checkbox",
            nonFilerTestTag = "purchaser_non_filer_checkbox",
            filerContentDesc = stringResource(R.string.cd_toggle_purchaser_filer),
            nonFilerContentDesc = stringResource(R.string.cd_toggle_purchaser_non_filer),
        )
        TableDivider()

        // Stamp Duty (1%)
        DualComputedRow(
            label = stringResource(R.string.label_stamp_duty),
            filerSubLabel = null,
            nonFilerSubLabel = null,
            filerValue = PropertyCalculatorEngine.formatAmount(uiState.stampDutyFiler),
            nonFilerValue = PropertyCalculatorEngine.formatAmount(uiState.stampDutyNonFiler),
            filerActive = uiState.purchaserFilerChecked,
            nonFilerActive = uiState.purchaserNonFilerChecked,
            useFilerTintForBoth = true,
            filerTag = "stamp_filer_text",
            nonFilerTag = "stamp_non_filer_text",
        )
        TableDivider()

        // Registration/PLRA Fee
        DualComputedRow(
            label = stringResource(R.string.label_registration_plra_fee),
            filerSubLabel = null,
            nonFilerSubLabel = null,
            filerValue = PropertyCalculatorEngine.formatAmount(uiState.registrationFeeFiler),
            nonFilerValue = PropertyCalculatorEngine.formatAmount(uiState.registrationFeeNonFiler),
            filerActive = uiState.purchaserFilerChecked,
            nonFilerActive = uiState.purchaserNonFilerChecked,
            useFilerTintForBoth = true,
            filerTag = "reg_filer_text",
            nonFilerTag = "reg_non_filer_text",
        )
        TableDivider()

        // Advance Tax
        DualComputedRow(
            label = stringResource(R.string.label_advance_tax),
            filerSubLabel = stringResource(R.string.rate_purchaser_adv_filer),
            nonFilerSubLabel = stringResource(R.string.rate_purchaser_adv_non_filer),
            filerValue = PropertyCalculatorEngine.formatAmount(uiState.advanceTaxFiler),
            nonFilerValue = PropertyCalculatorEngine.formatAmount(uiState.advanceTaxNonFiler),
            filerActive = uiState.purchaserFilerChecked,
            nonFilerActive = uiState.purchaserNonFilerChecked,
            filerTag = "adv_filer_text",
            nonFilerTag = "adv_non_filer_text",
        )
        TableDivider()

        // Inteqal Fee
        DualInputRow(
            label = stringResource(R.string.label_inteqal_fee),
            filerValue = uiState.inteqalFilerInput,
            nonFilerValue = uiState.inteqalNonFilerInput,
            onFilerChanged = onInteqalFilerChanged,
            onNonFilerChanged = onInteqalNonFilerChanged,
            filerActive = uiState.purchaserFilerChecked,
            nonFilerActive = uiState.purchaserNonFilerChecked,
            filerTag = "inteqal_filer_input",
            nonFilerTag = "inteqal_non_filer_input",
        )
        TableDivider()

        // Services Charges
        DualInputRow(
            label = stringResource(R.string.label_services_charges),
            filerValue = uiState.svcFilerInput,
            nonFilerValue = uiState.svcNonFilerInput,
            onFilerChanged = onSvcFilerChanged,
            onNonFilerChanged = onSvcNonFilerChanged,
            filerActive = uiState.purchaserFilerChecked,
            nonFilerActive = uiState.purchaserNonFilerChecked,
            imeActionLast = ImeAction.Done,
            filerTag = "svc_filer_input",
            nonFilerTag = "svc_non_filer_input",
        )
        TableDivider()

        // Purchaser Total
        DualTotalRow(
            label = stringResource(R.string.label_total),
            filerTotal = PropertyCalculatorEngine.formatAmount(uiState.purchaserTotalFiler),
            nonFilerTotal = PropertyCalculatorEngine.formatAmount(uiState.purchaserTotalNonFiler),
            filerTag = "purchaser_total_filer_text",
            nonFilerTag = "purchaser_total_non_filer_text",
        )
    }
}

@Composable
fun QuickContextBanner(
    propertyValue: Double,
    clientName: String,
    modifier: Modifier = Modifier,
) {
    val aldColors = LocalAldColors.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = aldColors.totalRowBg,
        border = BorderStroke(1.5.dp, aldColors.cardBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.label_total_property_value),
                    style = MaterialTheme.typography.labelMedium,
                    color = aldColors.totalRowText,
                )
                if (clientName.isNotBlank()) {
                    Text(
                        text = clientName.trim(),
                        style = MaterialTheme.typography.bodySmall,
                        color = aldColors.rowLabelText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Text(
                text = PropertyCalculatorEngine.formatPkr(propertyValue),
                style = NumericFigureStyle.copy(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                ),
                color = aldColors.totalRowText,
            )
        }
    }
}

@Composable
fun SummaryBreakdownCard(
    uiState: PropertyCalculatorUiState,
    modifier: Modifier = Modifier,
) {
    val aldColors = LocalAldColors.current

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (uiState.propertyValue <= 0.0) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                color = aldColors.yellowInputBg,
                border = BorderStroke(1.dp, aldColors.cellBorder),
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = null,
                        tint = aldColors.rowLabelDarkText,
                    )
                    Text(
                        text = stringResource(R.string.summary_empty_tip),
                        style = MaterialTheme.typography.bodySmall,
                        color = aldColors.inputText,
                    )
                }
            }
        }

        AldTableCard {
            SectionBannerHeader(title = stringResource(R.string.summary_grand_seller_purchaser))
            TableDivider()

            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                Box(
                    modifier = Modifier
                        .weight(0.40f)
                        .fillMaxHeight()
                        .background(aldColors.rowLabelBg)
                        .padding(horizontal = 10.dp, vertical = 10.dp),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    Text(
                        text = stringResource(R.string.col_item),
                        style = MaterialTheme.typography.labelMedium,
                        color = aldColors.rowLabelText,
                    )
                }
                VerticalCellDivider()
                Box(
                    modifier = Modifier
                        .weight(0.30f)
                        .fillMaxHeight()
                        .background(aldColors.filerHeaderBg)
                        .padding(horizontal = 8.dp, vertical = 10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = stringResource(R.string.col_filer),
                        style = MaterialTheme.typography.labelMedium,
                        color = aldColors.filerHeaderText,
                    )
                }
                VerticalCellDivider()
                Box(
                    modifier = Modifier
                        .weight(0.30f)
                        .fillMaxHeight()
                        .background(aldColors.nonFilerHeaderBg)
                        .padding(horizontal = 8.dp, vertical = 10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = stringResource(R.string.col_non_filer),
                        style = MaterialTheme.typography.labelMedium,
                        color = aldColors.nonFilerHeaderText,
                    )
                }
            }
            TableDivider()

            SummarySingleValueRow(
                label = stringResource(R.string.label_total_property_value),
                value = PropertyCalculatorEngine.formatPkr(uiState.propertyValue),
            )
            TableDivider()

            DualComputedRow(
                label = stringResource(R.string.label_seller_total),
                filerSubLabel = null,
                nonFilerSubLabel = null,
                filerValue = PropertyCalculatorEngine.formatAmount(uiState.sellerTotalFiler),
                nonFilerValue = PropertyCalculatorEngine.formatAmount(uiState.sellerTotalNonFiler),
                filerActive = uiState.sellerFilerChecked,
                nonFilerActive = uiState.sellerNonFilerChecked,
            )
            TableDivider()

            DualComputedRow(
                label = stringResource(R.string.label_purchaser_total),
                filerSubLabel = null,
                nonFilerSubLabel = null,
                filerValue = PropertyCalculatorEngine.formatAmount(uiState.purchaserTotalFiler),
                nonFilerValue = PropertyCalculatorEngine.formatAmount(uiState.purchaserTotalNonFiler),
                filerActive = uiState.purchaserFilerChecked,
                nonFilerActive = uiState.purchaserNonFilerChecked,
            )
            TableDivider()

            DualTotalRow(
                label = stringResource(R.string.summary_combined_total),
                filerTotal = PropertyCalculatorEngine.formatPkr(uiState.combinedFilerTotal),
                nonFilerTotal = PropertyCalculatorEngine.formatPkr(uiState.combinedNonFilerTotal),
            )
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, aldColors.cellBorder),
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = stringResource(R.string.summary_rate_reference),
                    style = MaterialTheme.typography.titleSmall,
                    color = aldColors.rowLabelDarkText,
                )
                Text(
                    text = stringResource(R.string.summary_rate_details),
                    style = MaterialTheme.typography.bodySmall,
                    color = aldColors.mutedText,
                )
            }
        }
    }
}

@Composable
fun AldFooterBanner(modifier: Modifier = Modifier) {
    val aldColors = LocalAldColors.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = aldColors.footerBg,
        shape = RoundedCornerShape(6.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(
                    imageVector = Icons.Filled.AccountBalance,
                    contentDescription = null,
                    tint = aldColors.footerTitleGold,
                    modifier = Modifier.size(14.dp),
                )
                Text(
                    text = stringResource(R.string.footer_firm_name),
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = 12.sp),
                    color = aldColors.footerTitleGold,
                )
            }
            Text(
                text = stringResource(R.string.footer_address),
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                color = aldColors.footerSubtitle,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
fun ActionButtonsBlock(
    onNativeShare: () -> Unit,
    onCopySummary: () -> Unit,
    onPrintReceipt: () -> Unit,
    onRequestReset: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val aldColors = LocalAldColors.current

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Primary Gold Export / Share Button -> Native Android Share Intent
        val goldBrush = Brush.linearGradient(
            colors = listOf(aldColors.exportGoldStart, aldColors.exportGoldEnd),
        )
        Button(
            onClick = onNativeShare,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .testTag("export_share_button"),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = aldColors.exportGoldText,
            ),
            contentPadding = PaddingValues(0.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(goldBrush, RoundedCornerShape(8.dp))
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        contentDescription = null,
                        tint = aldColors.exportGoldText,
                        modifier = Modifier.size(20.dp),
                    )
                    Text(
                        text = stringResource(R.string.action_export_share).uppercase(),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = aldColors.exportGoldText,
                    )
                }
            }
        }

        // Secondary Mobile Utilities: Copy Text & Print / Save PDF
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedButton(
                onClick = onCopySummary,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("copy_summary_button"),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.2.dp, aldColors.cardBorder),
            ) {
                Icon(
                    imageVector = Icons.Filled.ContentCopy,
                    contentDescription = null,
                    tint = aldColors.rowLabelDarkText,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.action_copy_summary),
                    style = MaterialTheme.typography.labelMedium,
                    color = aldColors.rowLabelDarkText,
                    maxLines = 1,
                )
            }

            OutlinedButton(
                onClick = onPrintReceipt,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("print_receipt_button"),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.2.dp, aldColors.cardBorder),
            ) {
                Icon(
                    imageVector = Icons.Filled.Print,
                    contentDescription = null,
                    tint = aldColors.rowLabelDarkText,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.action_print_receipt),
                    style = MaterialTheme.typography.labelMedium,
                    color = aldColors.rowLabelDarkText,
                    maxLines = 1,
                )
            }
        }

        // Reset All Fields (Red Gradient)
        val redBrush = Brush.linearGradient(
            colors = listOf(aldColors.resetRedStart, aldColors.resetRedEnd),
        )
        Button(
            onClick = onRequestReset,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("reset_all_button"),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = aldColors.resetRedText,
            ),
            contentPadding = PaddingValues(0.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(redBrush, RoundedCornerShape(8.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = null,
                        tint = aldColors.resetRedText,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = stringResource(R.string.action_reset_all),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                        color = aldColors.resetRedText,
                    )
                }
            }
        }
    }
}

// --- Internal Table Building Blocks ---

@Composable
private fun AldTableCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val aldColors = LocalAldColors.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(6.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(2.dp, aldColors.cardBorder),
        shadowElevation = 1.dp,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            content()
        }
    }
}

@Composable
private fun SectionBannerHeader(title: String) {
    val aldColors = LocalAldColors.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(aldColors.sectionHeaderBg)
            .padding(horizontal = 12.dp, vertical = 9.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall.copy(
                fontSize = 14.5.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.5.sp,
            ),
            color = Color.White,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun FilerNonFilerHeaderRow(
    filerChecked: Boolean,
    nonFilerChecked: Boolean,
    onFilerToggled: (Boolean) -> Unit,
    onNonFilerToggled: (Boolean) -> Unit,
    filerTestTag: String,
    nonFilerTestTag: String,
    filerContentDesc: String,
    nonFilerContentDesc: String,
) {
    val aldColors = LocalAldColors.current
    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        Box(
            modifier = Modifier
                .weight(0.40f)
                .fillMaxHeight()
                .background(aldColors.rowLabelBg),
        )
        VerticalCellDivider()
        Row(
            modifier = Modifier
                .weight(0.30f)
                .fillMaxHeight()
                .background(aldColors.filerHeaderBg)
                .clickable(role = Role.Checkbox) { onFilerToggled(!filerChecked) }
                .padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Checkbox(
                checked = filerChecked,
                onCheckedChange = onFilerToggled,
                colors = CheckboxDefaults.colors(
                    checkedColor = aldColors.subHeaderBg,
                    uncheckedColor = aldColors.filerHeaderText,
                ),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag(filerTestTag)
                    .semantics { contentDescription = filerContentDesc },
            )
            Text(
                text = stringResource(R.string.col_filer),
                style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.5.sp),
                color = aldColors.filerHeaderText,
                maxLines = 1,
            )
        }
        VerticalCellDivider()
        Row(
            modifier = Modifier
                .weight(0.30f)
                .fillMaxHeight()
                .background(aldColors.nonFilerHeaderBg)
                .clickable(role = Role.Checkbox) { onNonFilerToggled(!nonFilerChecked) }
                .padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Checkbox(
                checked = nonFilerChecked,
                onCheckedChange = onNonFilerToggled,
                colors = CheckboxDefaults.colors(
                    checkedColor = aldColors.nonFilerHeaderText,
                    uncheckedColor = aldColors.nonFilerHeaderText,
                ),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag(nonFilerTestTag)
                    .semantics { contentDescription = nonFilerContentDesc },
            )
            Text(
                text = stringResource(R.string.col_non_filer),
                style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp),
                color = aldColors.nonFilerHeaderText,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun DualComputedRow(
    label: String,
    filerSubLabel: String?,
    nonFilerSubLabel: String?,
    filerValue: String,
    nonFilerValue: String,
    filerActive: Boolean,
    nonFilerActive: Boolean,
    useFilerTintForBoth: Boolean = false,
    filerTag: String? = null,
    nonFilerTag: String? = null,
) {
    val aldColors = LocalAldColors.current
    val nonFilerBg = if (useFilerTintForBoth) aldColors.filerColBg else aldColors.nonFilerColBg

    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        TableLabelCell(
            text = label,
            modifier = Modifier.weight(0.40f).fillMaxHeight(),
        )
        VerticalCellDivider()
        ComputedValueCell(
            value = filerValue,
            rateHint = filerSubLabel,
            background = aldColors.filerColBg,
            active = filerActive,
            testTag = filerTag,
            modifier = Modifier.weight(0.30f).fillMaxHeight(),
        )
        VerticalCellDivider()
        ComputedValueCell(
            value = nonFilerValue,
            rateHint = nonFilerSubLabel,
            background = nonFilerBg,
            active = nonFilerActive,
            testTag = nonFilerTag,
            modifier = Modifier.weight(0.30f).fillMaxHeight(),
        )
    }
}

@Composable
private fun DualInputRow(
    label: String,
    filerValue: String,
    nonFilerValue: String,
    onFilerChanged: (String) -> Unit,
    onNonFilerChanged: (String) -> Unit,
    filerActive: Boolean,
    nonFilerActive: Boolean,
    imeActionLast: ImeAction = ImeAction.Next,
    filerTag: String,
    nonFilerTag: String,
) {
    val focusManager = LocalFocusManager.current
    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        TableLabelCell(
            text = label,
            modifier = Modifier.weight(0.40f).fillMaxHeight(),
        )
        VerticalCellDivider()
        TableInputCell(
            value = filerValue,
            onValueChange = onFilerChanged,
            placeholder = stringResource(R.string.hint_zero),
            textAlign = TextAlign.End,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = ImeAction.Next,
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Right) },
            ),
            active = filerActive,
            testTag = filerTag,
            modifier = Modifier.weight(0.30f).fillMaxHeight(),
        )
        VerticalCellDivider()
        TableInputCell(
            value = nonFilerValue,
            onValueChange = onNonFilerChanged,
            placeholder = stringResource(R.string.hint_zero),
            textAlign = TextAlign.End,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = imeActionLast,
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Down) },
                onDone = { focusManager.clearFocus() },
            ),
            active = nonFilerActive,
            testTag = nonFilerTag,
            modifier = Modifier.weight(0.30f).fillMaxHeight(),
        )
    }
}

@Composable
private fun DualTotalRow(
    label: String,
    filerTotal: String,
    nonFilerTotal: String,
    filerTag: String? = null,
    nonFilerTag: String? = null,
) {
    val aldColors = LocalAldColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .background(aldColors.totalRowBg),
    ) {
        Box(
            modifier = Modifier
                .weight(0.40f)
                .fillMaxHeight()
                .background(aldColors.totalRowBg)
                .padding(horizontal = 10.dp, vertical = 11.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 13.5.sp,
                ),
                color = aldColors.totalRowText,
            )
        }
        VerticalCellDivider()
        Box(
            modifier = Modifier
                .weight(0.30f)
                .fillMaxHeight()
                .padding(horizontal = 8.dp, vertical = 11.dp)
                .let { if (filerTag != null) it.testTag(filerTag) else it },
            contentAlignment = Alignment.CenterEnd,
        ) {
            Text(
                text = filerTotal,
                style = NumericFigureStyle.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp,
                ),
                color = aldColors.totalRowText,
                textAlign = TextAlign.End,
            )
        }
        VerticalCellDivider()
        Box(
            modifier = Modifier
                .weight(0.30f)
                .fillMaxHeight()
                .padding(horizontal = 8.dp, vertical = 11.dp)
                .let { if (nonFilerTag != null) it.testTag(nonFilerTag) else it },
            contentAlignment = Alignment.CenterEnd,
        ) {
            Text(
                text = nonFilerTotal,
                style = NumericFigureStyle.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp,
                ),
                color = aldColors.totalRowText,
                textAlign = TextAlign.End,
            )
        }
    }
}

@Composable
private fun SummarySingleValueRow(
    label: String,
    value: String,
) {
    val aldColors = LocalAldColors.current
    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        TableLabelCell(
            text = label,
            modifier = Modifier.weight(0.40f).fillMaxHeight(),
        )
        VerticalCellDivider()
        Box(
            modifier = Modifier
                .weight(0.60f)
                .fillMaxHeight()
                .background(aldColors.yellowInputBg)
                .padding(horizontal = 10.dp, vertical = 11.dp),
            contentAlignment = Alignment.CenterEnd,
        ) {
            Text(
                text = value,
                style = NumericFigureStyle.copy(fontSize = 14.5.sp, fontWeight = FontWeight.ExtraBold),
                color = aldColors.inputText,
            )
        }
    }
}

@Composable
private fun TableLabelCell(
    text: String,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Start,
) {
    val aldColors = LocalAldColors.current
    Box(
        modifier = modifier
            .background(aldColors.rowLabelBg)
            .padding(horizontal = 8.dp, vertical = 11.dp),
        contentAlignment = if (textAlign == TextAlign.Center) Alignment.Center else Alignment.CenterStart,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.5.sp,
                lineHeight = 16.sp,
            ),
            color = aldColors.rowLabelText,
            textAlign = textAlign,
        )
    }
}

@Composable
private fun ComputedValueCell(
    value: String,
    rateHint: String?,
    background: Color,
    active: Boolean,
    testTag: String?,
    modifier: Modifier = Modifier,
) {
    val aldColors = LocalAldColors.current
    Column(
        modifier = modifier
            .background(background)
            .alpha(if (active) 1f else 0.45f)
            .padding(horizontal = 8.dp, vertical = 9.dp)
            .let { if (testTag != null) it.testTag(testTag) else it },
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = value,
            style = NumericFigureStyle.copy(fontSize = 13.5.sp),
            color = aldColors.inputText,
            textAlign = TextAlign.End,
        )
        if (rateHint != null) {
            Text(
                text = rateHint,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                color = aldColors.mutedText,
            )
        }
    }
}

@Composable
private fun TableInputCell(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    textAlign: TextAlign,
    keyboardOptions: KeyboardOptions,
    keyboardActions: KeyboardActions,
    testTag: String,
    modifier: Modifier = Modifier,
    active: Boolean = true,
) {
    val aldColors = LocalAldColors.current
    Box(
        modifier = modifier
            .background(aldColors.yellowInputBg)
            .alpha(if (active) 1f else 0.55f)
            .heightIn(min = 48.dp)
            .padding(horizontal = 8.dp, vertical = 8.dp),
        contentAlignment = if (textAlign == TextAlign.Start) Alignment.CenterStart else Alignment.CenterEnd,
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = NumericFigureStyle.copy(
                color = aldColors.inputText,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.5.sp,
                textAlign = textAlign,
            ),
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            cursorBrush = SolidColor(aldColors.subHeaderBg),
            modifier = Modifier
                .fillMaxWidth()
                .testTag(testTag),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (textAlign == TextAlign.Start) Alignment.CenterStart else Alignment.CenterEnd,
                ) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = NumericFigureStyle.copy(
                                fontWeight = FontWeight.Normal,
                                fontSize = 13.sp,
                                textAlign = textAlign,
                            ),
                            color = aldColors.mutedText.copy(alpha = 0.65f),
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                    innerTextField()
                }
            },
        )
    }
}

@Composable
private fun TableDivider() {
    HorizontalDivider(
        thickness = 1.dp,
        color = LocalAldColors.current.cellBorder,
    )
}

@Composable
private fun VerticalCellDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .fillMaxHeight()
            .background(LocalAldColors.current.cellBorder),
    )
}
