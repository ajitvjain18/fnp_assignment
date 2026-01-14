package com.ajitjain.fnp.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.ajitjain.fnp.R

@Composable
fun NotificationsSettingsScreen(navHostController: NavHostController) {
    Scaffold(
        topBar = {
            NotificationsTopBar({
                navHostController.popBackStack()
            })
        },
        containerColor = Color.White
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            item {
                Text(
                    "Notifications",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }

            item {
                NotificationCard(
                    title = "Missed quiz in physics in yesterday",
                    time = "2 hours ago",
                    accentColor = Color(0xFFFFCC80),
                    backgroundColor = Color(0xFFFFF8E1)
                )
            }
            item { Spacer(modifier = Modifier.height(12.dp)) }

            item {
                NotificationCard(
                    title = "Badge earned",
                    time = "8 hours ago",
                    accentColor = Color(0xFFCE93D8),
                    backgroundColor = Color(0xFFF3E5F5)
                )
            }
            item { Spacer(modifier = Modifier.height(12.dp)) }

            item {
                NotificationCard(
                    title = "Teacher Note",
                    time = "1 day ago",
                    accentColor = Color(0xFF81C784),
                    backgroundColor = Color(0xFFE8F5E9)
                )
            }

            item {
                Text(
                    "Settings",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 32.dp, bottom = 16.dp)
                )
            }

            item {
                SettingsItem(
                    icon = painterResource(id = R.drawable.person),
                    title = "Switch Child",
                    subtitle = "Change active child profile"
                )
            }
            item {
                SettingsItem(
                    icon = painterResource(id = R.drawable.language),
                    title = "Language",
                    subtitle = "English"
                )
            }
            item {
                SettingsItem(
                    icon = painterResource(id = R.drawable.logout),
                    title = "Logout",
                    subtitle = "Sign out of your account",
                    titleColor = Color(0xFF1A1C1E),
                    iconTint = Color(0xFFFF4081)
                )
            }
        }
    }
}

@Composable
fun NotificationsTopBar(onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector =Icons.Default.ArrowBack ,
            contentDescription = "Back",
            modifier = Modifier
                .size(20.dp)
                .clickable { onBackClick() }
        )
        Text(
            text = "Notifications & Settings",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun NotificationCard(
    title: String,
    time: String,
    accentColor: Color,
    backgroundColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(accentColor)
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = time, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun SettingsItem(
    icon: Painter,
    title: String,
    subtitle: String,
    titleColor: Color = Color.Black,
    iconTint: Color = Color.Black
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .clickable { /* Handle Click */ },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = iconTint
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = title, fontWeight = FontWeight.Bold, color = titleColor, fontSize = 15.sp)
            Text(text = subtitle, color = Color.Gray, fontSize = 13.sp)
        }
    }
}