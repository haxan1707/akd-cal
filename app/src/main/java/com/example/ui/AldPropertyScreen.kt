package com.example.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.HomeWork
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.calculator.CalculatorSection
import com.example.calculator.PropertyCalculatorEngine
import com.example.calculator.PropertyCalculatorUiState
import com.example.calculator.PropertyCalculatorViewModel
import com.example.ui.components.ActionButtonsBlock
import com.example.ui.components.AldFooterBanner
import com.example.ui.components.AldTopHeader
import com.example.ui.components.PropertyInfoCard
import com.example.ui.components.PurchaserChargesCard
import com.example.ui.components.QuickContextBanner
import com.example.ui.components.SellerTaxCard
import com.example.ui.components.SummaryBreakdownCard
import com.example.ui.theme.LocalAldColors
import kotlinx.coroutines.launch

@Composable
fun AldPropertyScreen(
    viewModel: PropertyCalculatorViewModel,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var showResetDialog by rememberSaveable { mutableStateOf(false) }

    BackHandler(enabled = uiState.activeSection != CalculatorSection.ALL) {
        viewModel.selectSection(CalculatorSection.ALL)
    }

    val triggerNativeShare = {
        shareCalculationViaIntent(
            context = context,
            clientName = uiState.clientName,
            summaryText = viewModel.buildShareText(),
            onError = {
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(context.getString(R.string.toast_no_share_app))
                }
            },
        )
    }

    val triggerCopySummary = {
        clipboardManager.setText(AnnotatedString(viewModel.buildShareText()))
        coroutineScope.launch {
            snackbarHostState.showSnackbar(context.getString(R.string.toast_copied_clipboard))
        }
    }

    val triggerPrint = {
        printCalculationHtml(
            context = context,
            html = viewModel.buildPrintableHtml(),
            onError = {
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(context.getString(R.string.toast_print_error))
                }
            },
        )
    }

    val triggerDial = { phoneDigits: String ->
        val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneDigits"))
        try {
            context.startActivity(dialIntent)
        } catch (_: ActivityNotFoundException) {
            // No dialer installed on device; silently ignore
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp
        val useWideTwoColumn = maxWidth >= 840.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useNavigationRail) {
                    AldBottomNavigationBar(
                        activeSection = uiState.activeSection,
                        onSelectSection = viewModel::selectSection,
                    )
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .imePadding(),
            ) {
                if (useNavigationRail) {
                    AldNavigationRail(
                        activeSection = uiState.activeSection,
                        onSelectSection = viewModel::selectSection,
                        onShareClick = triggerNativeShare,
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                ) {
                    AldTopHeader(
                        onDialPhone = triggerDial,
                        modifier = Modifier.then(
                            if (useNavigationRail) Modifier.statusBarsPadding() else Modifier
                        ),
                    )

                    val scrollState = rememberScrollState()
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .verticalScroll(scrollState),
                        contentAlignment = Alignment.TopCenter,
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = if (useWideTwoColumn) 920.dp else 600.dp)
                                .padding(horizontal = 10.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            AnimatedContent(
                                targetState = uiState.activeSection,
                                transitionSpec = {
                                    fadeIn(animationSpec = tween(180)) togetherWith
                                        fadeOut(animationSpec = tween(150))
                                },
                                label = "section_content_transition",
                            ) { section ->
                                when (section) {
                                    CalculatorSection.ALL -> AllSectionsContent(
                                        uiState = uiState,
                                        useWideTwoColumn = useWideTwoColumn,
                                        viewModel = viewModel,
                                        onNativeShare = triggerNativeShare,
                                        onCopySummary = { triggerCopySummary() },
                                        onPrintReceipt = triggerPrint,
                                        onRequestReset = { showResetDialog = true },
                                    )

                                    CalculatorSection.SELLER -> SellerFocusedContent(
                                        uiState = uiState,
                                        viewModel = viewModel,
                                        onNativeShare = triggerNativeShare,
                                        onCopySummary = { triggerCopySummary() },
                                        onPrintReceipt = triggerPrint,
                                        onRequestReset = { showResetDialog = true },
                                    )

                                    CalculatorSection.PURCHASER -> PurchaserFocusedContent(
                                        uiState = uiState,
                                        viewModel = viewModel,
                                        onNativeShare = triggerNativeShare,
                                        onCopySummary = { triggerCopySummary() },
                                        onPrintReceipt = triggerPrint,
                                        onRequestReset = { showResetDialog = true },
                                    )

                                    CalculatorSection.SUMMARY -> SummaryFocusedContent(
                                        uiState = uiState,
                                        onNativeShare = triggerNativeShare,
                                        onCopySummary = { triggerCopySummary() },
                                        onPrintReceipt = triggerPrint,
                                        onRequestReset = { showResetDialog = true },
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                    }
                }
            }
        }
    }

    if (showResetDialog) {
        val aldColors = LocalAldColors.current
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Text(
                    text = stringResource(R.string.reset_dialog_title),
                    style = MaterialTheme.typography.titleMedium,
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.reset_dialog_message),
                    style = MaterialTheme.typography.bodyMedium,
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        viewModel.resetAll()
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar(context.getString(R.string.toast_fields_reset))
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = aldColors.resetRedStart),
                    modifier = Modifier.testTag("confirm_reset_button"),
                ) {
                    Text(
                        text = stringResource(R.string.reset_dialog_confirm),
                        fontWeight = FontWeight.Bold,
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showResetDialog = false },
                    modifier = Modifier.testTag("cancel_reset_button"),
                ) {
                    Text(text = stringResource(R.string.reset_dialog_cancel))
                }
            },
        )
    }
}

@Composable
private fun AllSectionsContent(
    uiState: PropertyCalculatorUiState,
    useWideTwoColumn: Boolean,
    viewModel: PropertyCalculatorViewModel,
    onNativeShare: () -> Unit,
    onCopySummary: () -> Unit,
    onPrintReceipt: () -> Unit,
    onRequestReset: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        PropertyInfoCard(
            uiState = uiState,
            onClientNameChanged = viewModel::onClientNameChanged,
            onMauzaChanged = viewModel::onMauzaChanged,
            onDcRateChanged = viewModel::onDcRateChanged,
            onMarlaChanged = viewModel::onMarlaChanged,
        )

        if (useWideTwoColumn) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                SellerTaxCard(
                    uiState = uiState,
                    onSellerFilerToggled = viewModel::onSellerFilerToggled,
                    onSellerNonFilerToggled = viewModel::onSellerNonFilerToggled,
                    onFardFilerChanged = viewModel::onFardFilerChanged,
                    onFardNonFilerChanged = viewModel::onFardNonFilerChanged,
                    onAppFilerChanged = viewModel::onAppFilerChanged,
                    onAppNonFilerChanged = viewModel::onAppNonFilerChanged,
                    onVeriFilerChanged = viewModel::onVeriFilerChanged,
                    onVeriNonFilerChanged = viewModel::onVeriNonFilerChanged,
                    modifier = Modifier.weight(1f),
                )
                PurchaserChargesCard(
                    uiState = uiState,
                    onPurchaserFilerToggled = viewModel::onPurchaserFilerToggled,
                    onPurchaserNonFilerToggled = viewModel::onPurchaserNonFilerToggled,
                    onInteqalFilerChanged = viewModel::onInteqalFilerChanged,
                    onInteqalNonFilerChanged = viewModel::onInteqalNonFilerChanged,
                    onSvcFilerChanged = viewModel::onSvcFilerChanged,
                    onSvcNonFilerChanged = viewModel::onSvcNonFilerChanged,
                    modifier = Modifier.weight(1f),
                )
            }
        } else {
            SellerTaxCard(
                uiState = uiState,
                onSellerFilerToggled = viewModel::onSellerFilerToggled,
                onSellerNonFilerToggled = viewModel::onSellerNonFilerToggled,
                onFardFilerChanged = viewModel::onFardFilerChanged,
                onFardNonFilerChanged = viewModel::onFardNonFilerChanged,
                onAppFilerChanged = viewModel::onAppFilerChanged,
                onAppNonFilerChanged = viewModel::onAppNonFilerChanged,
                onVeriFilerChanged = viewModel::onVeriFilerChanged,
                onVeriNonFilerChanged = viewModel::onVeriNonFilerChanged,
            )
            PurchaserChargesCard(
                uiState = uiState,
                onPurchaserFilerToggled = viewModel::onPurchaserFilerToggled,
                onPurchaserNonFilerToggled = viewModel::onPurchaserNonFilerToggled,
                onInteqalFilerChanged = viewModel::onInteqalFilerChanged,
                onInteqalNonFilerChanged = viewModel::onInteqalNonFilerChanged,
                onSvcFilerChanged = viewModel::onSvcFilerChanged,
                onSvcNonFilerChanged = viewModel::onSvcNonFilerChanged,
            )
        }

        AldFooterBanner()

        ActionButtonsBlock(
            onNativeShare = onNativeShare,
            onCopySummary = onCopySummary,
            onPrintReceipt = onPrintReceipt,
            onRequestReset = onRequestReset,
        )
    }
}

@Composable
private fun SellerFocusedContent(
    uiState: PropertyCalculatorUiState,
    viewModel: PropertyCalculatorViewModel,
    onNativeShare: () -> Unit,
    onCopySummary: () -> Unit,
    onPrintReceipt: () -> Unit,
    onRequestReset: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        QuickContextBanner(
            propertyValue = uiState.propertyValue,
            clientName = uiState.clientName,
        )
        SellerTaxCard(
            uiState = uiState,
            onSellerFilerToggled = viewModel::onSellerFilerToggled,
            onSellerNonFilerToggled = viewModel::onSellerNonFilerToggled,
            onFardFilerChanged = viewModel::onFardFilerChanged,
            onFardNonFilerChanged = viewModel::onFardNonFilerChanged,
            onAppFilerChanged = viewModel::onAppFilerChanged,
            onAppNonFilerChanged = viewModel::onAppNonFilerChanged,
            onVeriFilerChanged = viewModel::onVeriFilerChanged,
            onVeriNonFilerChanged = viewModel::onVeriNonFilerChanged,
        )
        ActionButtonsBlock(
            onNativeShare = onNativeShare,
            onCopySummary = onCopySummary,
            onPrintReceipt = onPrintReceipt,
            onRequestReset = onRequestReset,
        )
    }
}

@Composable
private fun PurchaserFocusedContent(
    uiState: PropertyCalculatorUiState,
    viewModel: PropertyCalculatorViewModel,
    onNativeShare: () -> Unit,
    onCopySummary: () -> Unit,
    onPrintReceipt: () -> Unit,
    onRequestReset: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        QuickContextBanner(
            propertyValue = uiState.propertyValue,
            clientName = uiState.clientName,
        )
        PurchaserChargesCard(
            uiState = uiState,
            onPurchaserFilerToggled = viewModel::onPurchaserFilerToggled,
            onPurchaserNonFilerToggled = viewModel::onPurchaserNonFilerToggled,
            onInteqalFilerChanged = viewModel::onInteqalFilerChanged,
            onInteqalNonFilerChanged = viewModel::onInteqalNonFilerChanged,
            onSvcFilerChanged = viewModel::onSvcFilerChanged,
            onSvcNonFilerChanged = viewModel::onSvcNonFilerChanged,
        )
        ActionButtonsBlock(
            onNativeShare = onNativeShare,
            onCopySummary = onCopySummary,
            onPrintReceipt = onPrintReceipt,
            onRequestReset = onRequestReset,
        )
    }
}

@Composable
private fun SummaryFocusedContent(
    uiState: PropertyCalculatorUiState,
    onNativeShare: () -> Unit,
    onCopySummary: () -> Unit,
    onPrintReceipt: () -> Unit,
    onRequestReset: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SummaryBreakdownCard(uiState = uiState)
        AldFooterBanner()
        ActionButtonsBlock(
            onNativeShare = onNativeShare,
            onCopySummary = onCopySummary,
            onPrintReceipt = onPrintReceipt,
            onRequestReset = onRequestReset,
        )
    }
}

@Composable
private fun AldBottomNavigationBar(
    activeSection: CalculatorSection,
    onSelectSection: (CalculatorSection) -> Unit,
) {
    val aldColors = LocalAldColors.current
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp,
        windowInsets = WindowInsets.navigationBars,
    ) {
        NavigationBarItem(
            selected = activeSection == CalculatorSection.ALL,
            onClick = { onSelectSection(CalculatorSection.ALL) },
            icon = {
                Icon(
                    imageVector = if (activeSection == CalculatorSection.ALL) {
                        Icons.Filled.Calculate
                    } else {
                        Icons.Outlined.Calculate
                    },
                    contentDescription = null,
                )
            },
            label = { Text(stringResource(R.string.nav_all), maxLines = 1) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = aldColors.totalRowText,
                selectedTextColor = aldColors.totalRowText,
                indicatorColor = aldColors.totalRowBg,
            ),
            modifier = Modifier.testTag("nav_all_tab"),
        )
        NavigationBarItem(
            selected = activeSection == CalculatorSection.SELLER,
            onClick = { onSelectSection(CalculatorSection.SELLER) },
            icon = {
                Icon(
                    imageVector = if (activeSection == CalculatorSection.SELLER) {
                        Icons.Filled.Gavel
                    } else {
                        Icons.Outlined.Gavel
                    },
                    contentDescription = null,
                )
            },
            label = { Text(stringResource(R.string.nav_seller), maxLines = 1) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = aldColors.totalRowText,
                selectedTextColor = aldColors.totalRowText,
                indicatorColor = aldColors.totalRowBg,
            ),
            modifier = Modifier.testTag("nav_seller_tab"),
        )
        NavigationBarItem(
            selected = activeSection == CalculatorSection.PURCHASER,
            onClick = { onSelectSection(CalculatorSection.PURCHASER) },
            icon = {
                Icon(
                    imageVector = if (activeSection == CalculatorSection.PURCHASER) {
                        Icons.Filled.HomeWork
                    } else {
                        Icons.Outlined.HomeWork
                    },
                    contentDescription = null,
                )
            },
            label = { Text(stringResource(R.string.nav_purchaser), maxLines = 1) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = aldColors.totalRowText,
                selectedTextColor = aldColors.totalRowText,
                indicatorColor = aldColors.totalRowBg,
            ),
            modifier = Modifier.testTag("nav_purchaser_tab"),
        )
        NavigationBarItem(
            selected = activeSection == CalculatorSection.SUMMARY,
            onClick = { onSelectSection(CalculatorSection.SUMMARY) },
            icon = {
                Icon(
                    imageVector = if (activeSection == CalculatorSection.SUMMARY) {
                        Icons.AutoMirrored.Filled.ReceiptLong
                    } else {
                        Icons.Outlined.ReceiptLong
                    },
                    contentDescription = null,
                )
            },
            label = { Text(stringResource(R.string.nav_summary), maxLines = 1) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = aldColors.totalRowText,
                selectedTextColor = aldColors.totalRowText,
                indicatorColor = aldColors.totalRowBg,
            ),
            modifier = Modifier.testTag("nav_summary_tab"),
        )
    }
}

@Composable
private fun AldNavigationRail(
    activeSection: CalculatorSection,
    onSelectSection: (CalculatorSection) -> Unit,
    onShareClick: () -> Unit,
) {
    val aldColors = LocalAldColors.current
    NavigationRail(
        containerColor = MaterialTheme.colorScheme.surface,
        header = {
            IconButton(
                onClick = onShareClick,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .testTag("rail_share_button"),
            ) {
                Icon(
                    imageVector = Icons.Filled.Share,
                    contentDescription = stringResource(R.string.action_share_short),
                    tint = aldColors.sectionHeaderBg,
                )
            }
        },
    ) {
        NavigationRailItem(
            selected = activeSection == CalculatorSection.ALL,
            onClick = { onSelectSection(CalculatorSection.ALL) },
            icon = {
                Icon(
                    imageVector = if (activeSection == CalculatorSection.ALL) {
                        Icons.Filled.Calculate
                    } else {
                        Icons.Outlined.Calculate
                    },
                    contentDescription = null,
                )
            },
            label = { Text(stringResource(R.string.nav_all)) },
            colors = NavigationRailItemDefaults.colors(
                selectedIconColor = aldColors.totalRowText,
                selectedTextColor = aldColors.totalRowText,
                indicatorColor = aldColors.totalRowBg,
            ),
            modifier = Modifier.testTag("rail_all_tab"),
        )
        NavigationRailItem(
            selected = activeSection == CalculatorSection.SELLER,
            onClick = { onSelectSection(CalculatorSection.SELLER) },
            icon = {
                Icon(
                    imageVector = if (activeSection == CalculatorSection.SELLER) {
                        Icons.Filled.Gavel
                    } else {
                        Icons.Outlined.Gavel
                    },
                    contentDescription = null,
                )
            },
            label = { Text(stringResource(R.string.nav_seller)) },
            colors = NavigationRailItemDefaults.colors(
                selectedIconColor = aldColors.totalRowText,
                selectedTextColor = aldColors.totalRowText,
                indicatorColor = aldColors.totalRowBg,
            ),
            modifier = Modifier.testTag("rail_seller_tab"),
        )
        NavigationRailItem(
            selected = activeSection == CalculatorSection.PURCHASER,
            onClick = { onSelectSection(CalculatorSection.PURCHASER) },
            icon = {
                Icon(
                    imageVector = if (activeSection == CalculatorSection.PURCHASER) {
                        Icons.Filled.HomeWork
                    } else {
                        Icons.Outlined.HomeWork
                    },
                    contentDescription = null,
                )
            },
            label = { Text(stringResource(R.string.nav_purchaser)) },
            colors = NavigationRailItemDefaults.colors(
                selectedIconColor = aldColors.totalRowText,
                selectedTextColor = aldColors.totalRowText,
                indicatorColor = aldColors.totalRowBg,
            ),
            modifier = Modifier.testTag("rail_purchaser_tab"),
        )
        NavigationRailItem(
            selected = activeSection == CalculatorSection.SUMMARY,
            onClick = { onSelectSection(CalculatorSection.SUMMARY) },
            icon = {
                Icon(
                    imageVector = if (activeSection == CalculatorSection.SUMMARY) {
                        Icons.AutoMirrored.Filled.ReceiptLong
                    } else {
                        Icons.Outlined.ReceiptLong
                    },
                    contentDescription = null,
                )
            },
            label = { Text(stringResource(R.string.nav_summary)) },
            colors = NavigationRailItemDefaults.colors(
                selectedIconColor = aldColors.totalRowText,
                selectedTextColor = aldColors.totalRowText,
                indicatorColor = aldColors.totalRowBg,
            ),
            modifier = Modifier.testTag("rail_summary_tab"),
        )
    }
}

private fun shareCalculationViaIntent(
    context: Context,
    clientName: String,
    summaryText: String,
    onError: () -> Unit,
) {
    val subject = if (clientName.isNotBlank()) {
        context.getString(R.string.share_subject, clientName.trim())
    } else {
        context.getString(R.string.share_subject_default)
    }
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, summaryText)
    }
    val chooserIntent = Intent.createChooser(
        sendIntent,
        context.getString(R.string.share_chooser_title),
    )
    try {
        context.startActivity(chooserIntent)
    } catch (_: ActivityNotFoundException) {
        onError()
    }
}

private fun printCalculationHtml(
    context: Context,
    html: String,
    onError: () -> Unit,
) {
    val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager
    if (printManager == null) {
        onError()
        return
    }
    try {
        val webView = WebView(context)
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String) {
                val jobName = context.getString(R.string.share_subject_default)
                val printAdapter = view.createPrintDocumentAdapter(jobName)
                printManager.print(
                    jobName,
                    printAdapter,
                    PrintAttributes.Builder().build(),
                )
            }
        }
        webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
    } catch (_: Exception) {
        onError()
    }
}
