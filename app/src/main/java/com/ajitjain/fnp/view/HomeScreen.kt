package com.ajitjain.fnp.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.ajitjain.fnp.R
import com.ajitjain.fnp.Routes

@Composable
fun DashboardScreen(navHostController: NavHostController) {
    Scaffold(
        topBar = { DashboardHeader(navHostController) },
        containerColor = Color.White
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item { StatsRow() }

            item { SectionHeader("Today’s Summary") }
            item { TodaySummaryCard() }

            item { SectionHeader("Weekly Overview") }
            item { WeeklyOverviewCard() }
        }
    }
}



@Composable
fun StatsRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatItem(title = "Availability", value = "Present", color = Color(0xFFE8F5E9), textColor = Color(0xFF4CAF50), weight = 1f)
        StatItem(title = "Quiz", value = "3 Attempt", color = Color(0xFFFFF3E0), textColor = Color(0xFFFB8C00), weight = 1f)
        StatItem(title = "Accuracy", value = "72%", color = Color(0xFFFFEBEE), textColor = Color(0xFFE91E63), weight = 1f)
    }
}

@Composable
fun RowScope.StatItem(
    title: String,
    value: String,
    color: Color,
    textColor: Color,
    weight: Float
) {
    Card(
        modifier = Modifier
            .weight(weight)
            .height(100.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        border = BorderStroke(1.dp, textColor.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(20.dp)
            )
            Column {
                Text(
                    text = title,
                    fontSize = 12.sp,
                    color = Color.Gray,
                    style = MaterialTheme.typography.labelSmall
                )
                Text(
                    text = value,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
            }
        }
    }
}
@Composable
fun TodaySummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFBF4FF)),
        border = BorderStroke(1.dp, Color(0xFFE1BEE7))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.summarylogo),
                contentDescription = null,
                modifier = Modifier.size(80.dp)
            )
            Text(text = "Focused", color = Color(0xFF9C27B0), fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(
                text = "“Struggles with Apply-level Math today.”",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1C1E)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White)
                Spacer(Modifier.width(8.dp))
                Text("Watch: Apply Pythagoras Theorem", color = Color.White)
            }
        }
    }
}
@Composable
fun WeeklyOverviewCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            OverviewTitle("Quiz Streak",R.drawable.questioncard)
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(4) {
                    Image(
                        painter = painterResource(id = R.drawable.check),
                        contentDescription = null,
                        modifier = Modifier.size(38.dp)
                    )
                }
                repeat(3) {
                    Image(
                        painter = painterResource(id = R.drawable.dashcheck),
                        contentDescription = null,
                        modifier = Modifier.size(38.dp)

                    )
                }
            }

            Spacer(Modifier.height(12.dp))
            OverviewTitle("Accuracy",R.drawable.target)
            Spacer(Modifier.height(12.dp))

            Text("68% correct", style = MaterialTheme.typography.bodySmall, color = Color.Gray)

            LinearProgressIndicator(
            progress = { .68f },
            modifier = Modifier.fillMaxWidth().height(12.dp).clip(CircleShape).padding(vertical = 4.dp),
            color = Color(0xFFE91E63),
            trackColor = Color(0xFFFFEBEE),
            strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )

            Spacer(Modifier.height(12.dp))
            OverviewTitle("Performance by Topic",R.drawable.topic)
        }
    }
}

@Composable
fun DashboardHeader(navHostController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Hello Ajit!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "10th Class",
                color = Color.Gray,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Box {
            IconButton(
                onClick = {
                    navHostController.navigate(Routes.NotificationScreen.route)
                },
                content= {
                    Icon(painter
                    = painterResource(id = R.drawable.notification),
                    contentDescription = "Notifications",
                    modifier = Modifier.size(28.dp),
                    tint = Color.Black,)
                }
            )

        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = Color.Black,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    )
}
@Composable
fun OverviewTitle(text:String, image: Int){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1C1E)
            )
            Image(
                painter = painterResource(id = image),
                contentDescription = "Topic Performance Chart",
                modifier = Modifier.size(40.dp),
                contentScale = ContentScale.Fit
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
        ){
            Image(
                painter = painterResource(id = R.drawable.line1),
                contentDescription = "Topic Performance Chart",
                modifier = Modifier
                    .height(40.dp)
                    .fillMaxWidth(),
            )
        }
    }
}