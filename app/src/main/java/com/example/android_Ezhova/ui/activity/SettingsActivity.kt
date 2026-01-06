package com.example.android_Ezhova.ui.activity

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.android_Ezhova.R
import androidx.core.content.ContextCompat
import com.example.android_Ezhova.ui.theme.SwitchThumbDisabled
import com.example.android_Ezhova.ui.theme.SwitchThumbEnabled
import com.example.android_Ezhova.ui.theme.SwitchTrackDisabled
import com.example.android_Ezhova.ui.theme.SwitchTrackEnabled
import com.example.android_Ezhova.ui.theme.TextBlack
import com.example.android_Ezhova.ui.theme.TextGray

// Экран настроек
@Composable
fun SettingsScreen(onBackClick: () -> Unit = {}) {
    val context = LocalContext.current
    // Состояние тёмной темы (просто UI-переключатель, он не работает и не должен пока что)
    var isDarkTheme by remember { mutableStateOf(false) }
    // Стили и условия
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .background(Color.White),
            contentAlignment = Alignment.CenterStart
        ) {

            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .padding(start = 16.dp)
                    .size(24.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.back_icon_description),
                    tint = TextBlack
                )
            }

            Text(
                text = stringResource(R.string.settings),
                color = TextBlack,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.align(Alignment.CenterStart).padding(start = 66.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(61.dp)
                    .clickable { isDarkTheme = !isDarkTheme }
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = stringResource(R.string.dark_theme_title),
                            fontSize = 16.sp,
                            color = TextBlack
                        )
                    }

                    CustomSwitch(
                        checked = isDarkTheme,
                        onCheckedChange = { isDarkTheme = it }
                    )
                }
            }

            SettingsSection(
                title = stringResource(R.string.share_app),
                iconRes = R.drawable.share,
                onClick = { shareApp(context) }
            )


            SettingsSection(
                title = stringResource(R.string.write_to_developers),
                iconRes = R.drawable.help,
                onClick = { writeToDevelopers(context) }
            )

            SettingsSection(
                title = stringResource(R.string.user_agreement),
                iconRes = R.drawable.keyboardarrowright,
                onClick = { openUserAgreement(context) }
            )
        }
    }
}


// Переиспользуемый компонент для пунктов настроек
@Composable
fun SettingsSection(
    title: String,
    iconRes: Int,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(61.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    color = TextBlack
                )
            }
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = TextGray
            )
        }
    }
}


// Функция Поделиться приложением
private fun shareApp(context: Context) {
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        // Текст для отправки
        putExtra(Intent.EXTRA_TEXT, context.getString(R.string.share_app_text))
    }

    // Диалог выбора приложения
    val chooserIntent = Intent.createChooser(
        shareIntent,
        context.getString(R.string.share_app)
    )

    ContextCompat.startActivity(context, chooserIntent, null)

}


// Функция Написать разработчикам
private fun writeToDevelopers(context: Context) {
    // Создаём интент для отправки email
    val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:") // Указываем что это email
        // Email
        putExtra(Intent.EXTRA_EMAIL, arrayOf(context.getString(R.string.developer_email)))
        // Тема письма
        putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.email_subject))
        // Текст письма
        putExtra(Intent.EXTRA_TEXT, context.getString(R.string.email_body))
    }

    ContextCompat.startActivity(context, emailIntent, null)
}


// Функция Открыть пользовательское соглашение
private fun openUserAgreement(context: Context) {
    val agreementUrl = context.getString(R.string.user_agreement_url)
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(agreementUrl))

    ContextCompat.startActivity(context, intent, null)
}


// Кастомный переключатель темы
@Composable
fun CustomSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val thumbPosition by animateDpAsState(
        targetValue = if (checked) 16.dp else 0.dp,
        animationSpec = tween(durationMillis = 200)
    )

    val trackColor by animateColorAsState(
        targetValue = if (checked) SwitchTrackEnabled else SwitchTrackDisabled,
        animationSpec = tween(durationMillis = 200)
    )

    val thumbColor by animateColorAsState(
        targetValue = if (checked) SwitchThumbEnabled else SwitchThumbDisabled,
        animationSpec = tween(durationMillis = 200)
    )

    Box(
        modifier = modifier
            .width(35.dp)
            .height(40.dp)
            .clickable { onCheckedChange(!checked) },
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .width(36.dp)
                .height(12.dp)
                .background(trackColor, RoundedCornerShape(6.dp))
        )

        Box(
            modifier = Modifier
                .size(20.dp)
                .offset(x = thumbPosition)
                .background(thumbColor, CircleShape)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SettingsScreenPreview() {
    SettingsScreen()
}