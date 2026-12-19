package com.clintmaples.openlevel.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.clintmaples.openlevel.ui.theme.Cyan
import com.clintmaples.openlevel.ui.theme.Foam
import com.clintmaples.openlevel.ui.theme.InkCard
import com.clintmaples.openlevel.ui.theme.Mist

@Composable
fun AboutIslfDialog(onDismiss: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    val maxCardHeight = (LocalConfiguration.current.screenHeightDp * 0.86f).dp
    val scrimInteraction = remember { MutableInteractionSource() }
    val cardInteraction = remember { MutableInteractionSource() }
    val linkStyle = SpanStyle(
        color = Cyan,
        textDecoration = TextDecoration.Underline,
    )
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = false,
        ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(
                    interactionSource = scrimInteraction,
                    indication = null,
                    onClick = onDismiss,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier
                    .padding(horizontal = 24.dp, vertical = 24.dp)
                    .widthIn(max = 480.dp)
                    .fillMaxWidth()
                    .heightIn(max = maxCardHeight)
                    .clickable(
                        interactionSource = cardInteraction,
                        indication = null,
                        onClick = {},
                    ),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = InkCard),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            ) {
                Column(
                    Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Text(
                        text = AboutIslfCopy.TITLE,
                        color = Foam,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = buildAnnotatedString {
                            append("Published by the ")
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Foam)) {
                                append(AboutIslfCopy.ORG_NAME)
                            }
                            append(", a 501(c)(3) tax-exempt nonprofit. Learn more at ")
                            withLink(
                                LinkAnnotation.Url(
                                    AboutIslfCopy.HOME_URL,
                                    styles = TextLinkStyles(style = linkStyle),
                                ) { uriHandler.openUri(AboutIslfCopy.HOME_URL) },
                            ) {
                                append(AboutIslfCopy.HOME_LABEL)
                            }
                            append(".")
                        },
                        color = Mist,
                        style = MaterialTheme.typography.bodyLarge,
                        lineHeight = 22.sp,
                    )
                    Text(
                        text = buildAnnotatedString {
                            append("This app is completely free with no paid features. If you'd like to support our mission, you can make a voluntary, tax-deductible charitable donation on our ")
                            withLink(
                                LinkAnnotation.Url(
                                    AboutIslfCopy.DONATE_URL,
                                    styles = TextLinkStyles(style = linkStyle),
                                ) { uriHandler.openUri(AboutIslfCopy.DONATE_URL) },
                            ) {
                                append(AboutIslfCopy.DONATE_LABEL)
                            }
                            append(".")
                        },
                        color = Mist,
                        style = MaterialTheme.typography.bodyLarge,
                        lineHeight = 22.sp,
                    )
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.align(Alignment.End),
                    ) {
                        Text(AboutIslfCopy.CLOSE)
                    }
                }
            }
        }
    }
}
