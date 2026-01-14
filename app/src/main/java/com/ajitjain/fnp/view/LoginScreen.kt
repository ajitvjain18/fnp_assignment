package com.ajitjain.fnp.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.ajitjain.fnp.R
import com.ajitjain.fnp.Routes

@Composable
fun SingInScreen(navHostController: NavHostController) {
    var userName by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp),
                contentAlignment = Alignment.Center
            ) {

                AvatarCircle(
                    painter = painterResource(id = R.drawable.img1),
                    modifier = Modifier.offset(x = (-70).dp, y = (-20).dp).size(200.dp)
                )
                AvatarCircle(
                    painter = painterResource(id = R.drawable.img2),
                    modifier = Modifier.offset(x = 70.dp, y = 10.dp).size(160.dp)
                )
                AvatarCircle(
                    painter = painterResource(id = R.drawable.img3),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(y = (-10).dp).size(160.dp),
                )
            }

            Text(
                text = "Welcome to Quizzy!",
                color = Color.White,
                textAlign = TextAlign.Center,
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp)
            )
        }

        val density = LocalDensity.current
        val curveRadiusPx = with(density) { 50.dp.toPx() }
        val cornerRadiusPx = with(density) { 40.dp.toPx() }

        Card(
            shape = WaveBottomShape(curveRadiusPx, cornerRadiusPx),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding( 12.dp)
                .clip(WaveBottomShape(curveRadiusPx, cornerRadiusPx))
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .padding(bottom = 60.dp), // Space for the scoop
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Let's Get you Signed in",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(24.dp))

                LoginTextField(value = userName, onValueChange = { userName = it }, label = "School ID")
                Spacer(modifier = Modifier.height(16.dp))
                LoginTextField(value = password, onValueChange = { password = it }, label = "Student ID")
            }
        }

        Text(
            text = "Sign in",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 28.dp)
                .clickable { navHostController.navigate(Routes.DashBoardScreen.route) }
        )
    }
}

@Composable
fun AvatarCircle(painter: Painter, modifier: Modifier = Modifier) {
    Image(
        painter = painter,
        contentDescription = null,
        modifier = modifier
    )
}

@Composable
fun LoginTextField(value: String, onValueChange: (String) -> Unit, label: String) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(label, color = Color.LightGray) },
        singleLine = true,
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = Color(0xFFF7F8FA),
            focusedContainerColor = Color(0xFFF7F8FA),
            unfocusedBorderColor = Color(0xFFEBECEF),
            focusedBorderColor = Color.LightGray
        )
    )

}