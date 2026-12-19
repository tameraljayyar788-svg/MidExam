
package com.example.midexam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.midexam.ui.theme.MidExamTheme

private val PrimaryGreen = Color(0xFF059372)
private val DarkGreen = Color(0xFF007F6A)
private val MainBlack = Color(0xFF000000)
private val SecondaryText = Color(0xFF4F5A65)
private val LightGray = Color(0xFFB6B6B6)
private val BorderGray = Color(0xFFE9EAED)
private val White = Color(0xFFFFFFFF)
private val TitleColor = Color(0xFF252B38)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MidExamTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
private fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                onLoginClick = {
                    navController.navigate("order") {
                        launchSingleTop = true
                    }
                },
                onContactClick = {
                    navController.navigate("contact") {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("order") {
            OrderScreen()
        }

        composable("contact") {
            ContactScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
private fun LoginScreen(
    onLoginClick: () -> Unit,
    onContactClick: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
    ) {

        Spacer(modifier = Modifier.height(36.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = "App Logo",
                modifier = Modifier.size(25.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(6.dp))

            Text(
                text = "new App",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = PrimaryGreen
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Let's get started",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = TitleColor
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Login to your account",
            fontSize = 14.sp,
            color = LightGray
        )

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Email",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(6.dp))

        CustomTextField(
            value = email,
            onValueChange = { email = it },
            hint = "name@example.com",
            keyboardType = KeyboardType.Email
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Password",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(6.dp))

        CustomTextField(
            value = password,
            onValueChange = { password = it },
            hint = "••••••••••••",
            isPassword = true,
            passwordVisible = passwordVisible,
            onTogglePassword = {
                passwordVisible = !passwordVisible
            },
            keyboardType = KeyboardType.Password
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 5.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = "Forget Password?",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = PrimaryGreen,
                modifier = Modifier
                    .clickable { }
                    .padding(vertical = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = onLoginClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(7.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryGreen
            ),
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = "Login",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = White
            )
        }

        Spacer(modifier = Modifier.height(17.dp))

        Text(
            text = "Or login with account",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 12.sp,
            color = LightGray
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            SocialButton(
                icon = R.drawable.google,
                modifier = Modifier.weight(1f)
            )

            SocialButton(
                icon = R.drawable.apple,
                modifier = Modifier.weight(1f)
            )

            SocialButton(
                icon = R.drawable.facebook,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = onContactClick,
            modifier = Modifier
                .width(145.dp)
                .height(42.dp)
                .align(Alignment.CenterHorizontally),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black
            ),
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = "Contact",
                fontSize = 14.sp,
                color = White
            )
        }

        Spacer(modifier = Modifier.height(35.dp))
    }
}

@Composable
private fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePassword: () -> Unit = {},
    keyboardType: KeyboardType = KeyboardType.Text
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(42.dp)
            .border(
                width = 1.dp,
                color = BorderGray,
                shape = RoundedCornerShape(8.dp)
            )
            .background(
                color = White,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f),
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 12.sp,
                color = MainBlack
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType
            ),
            visualTransformation = if (isPassword && !passwordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            decorationBox = { innerTextField ->

                Box(
                    contentAlignment = Alignment.CenterStart
                ) {

                    if (value.isEmpty()) {
                        Text(
                            text = hint,
                            fontSize = 12.sp,
                            color = LightGray
                        )
                    }

                    innerTextField()
                }
            }
        )

        if (isPassword) {

            Spacer(modifier = Modifier.width(8.dp))

            Image(
                painter = painterResource(R.drawable.eye),
                contentDescription = "Toggle password visibility",
                modifier = Modifier
                    .size(19.dp)
                    .clickable {
                        onTogglePassword()
                    }
            )
        }
    }
}

@Composable
private fun SocialButton(
    icon: Int,
    modifier: Modifier = Modifier
) {

    OutlinedButton(
        onClick = { },
        modifier = modifier.height(40.dp),
        shape = RoundedCornerShape(8.dp),
        contentPadding = PaddingValues(4.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            BorderGray
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = White
        )
    ) {

        Image(
            painter = painterResource(icon),
            contentDescription = "Social Login",
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun OrderScreen() {

    val orderItems = listOf(
        false,
        true,
        true,
        true,
        true
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFA)),
        contentPadding = PaddingValues(
            start = 20.dp,
            end = 20.dp,
            top = 16.dp,
            bottom = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Order Items",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MainBlack
                )
            }
        }

        item {
            Text(
                text = "My Order",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TitleColor,
                modifier = Modifier.padding(
                    top = 5.dp,
                    bottom = 7.dp
                )
            )
        }

        items(orderItems) { isRated ->
            OrderListItem(isRated = isRated)
        }

        item {
            Spacer(modifier = Modifier.height(52.dp))
        }

        item {
            Text(
                text = "Address",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = TitleColor,
                modifier = Modifier.padding(bottom = 6.dp)
            )
        }

        item {
            AddressCard()
        }
    }
}

@Composable
private fun OrderListItem(
    isRated: Boolean
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(R.drawable.pizza),
                contentDescription = "Beef Burger",
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(11.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "Beef Burger",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TitleColor
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = "5.3 $",
                    fontSize = 12.sp,
                    color = SecondaryText
                )
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "1 pcs",
                    fontSize = 13.sp,
                    color = MainBlack
                )

                Spacer(modifier = Modifier.height(2.dp))

                if (isRated) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = "★",
                            fontSize = 17.sp,
                            color = Color(0xFFFFC13B)
                        )

                        Spacer(modifier = Modifier.width(3.dp))

                        Text(
                            text = "4.5",
                            fontSize = 12.sp,
                            color = SecondaryText
                        )
                    }

                } else {

                    Text(
                        text = "not rated",
                        fontSize = 12.sp,
                        color = Color(0xFF73A0D2)
                    )
                }
            }
        }
    }
}

@Composable
private fun AddressCard() {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = 16.dp,
                    vertical = 12.dp
                ),
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Current Location",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = TitleColor
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = "Palestine, Gaza, Yafa ST 3113 / 2A",
                fontSize = 12.sp,
                color = LightGray
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ContactScreen(
    onBackClick: () -> Unit
) {

    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFA))
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(112.dp)
                .background(DarkGreen)
        )

        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = "Contact",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = White
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = onBackClick
                ) {
                    Image(
                        painter = painterResource(R.drawable.left_icon),
                        contentDescription = "Back",
                        modifier = Modifier.size(23.dp),
                        colorFilter = ColorFilter.tint(White)
                    )
                }
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = Color.Transparent
            )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 76.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 8.dp)
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(11.dp)
                ) {

                    Text(
                        text = "Contact Info",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = DarkGreen
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ContactFieldLabel("Full Name")

                    Spacer(modifier = Modifier.height(5.dp))

                    ContactTextField(
                        value = fullName,
                        onValueChange = { fullName = it },
                        placeholder = "Full Name"
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            ContactFieldLabel("Phone")

                            Spacer(modifier = Modifier.height(5.dp))

                            ContactTextField(
                                value = phone,
                                onValueChange = { phone = it },
                                placeholder = "966 XXXX XXXX",
                                keyboardType = KeyboardType.Phone
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            ContactFieldLabel("Email")

                            Spacer(modifier = Modifier.height(5.dp))

                            ContactTextField(
                                value = email,
                                onValueChange = { email = it },
                                placeholder = "Email",
                                keyboardType = KeyboardType.Email
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(13.dp))

                    ContactFieldLabel("Address Details")

                    Spacer(modifier = Modifier.height(5.dp))

                    ContactTextField(
                        value = address,
                        onValueChange = { address = it },
                        placeholder = "Jbe Dubai, emara street",
                        singleLine = false,
                        modifier = Modifier.height(115.dp)
                    )

                    Spacer(modifier = Modifier.height(27.dp))

                    Button(
                        onClick = {
                        },
                        modifier = Modifier
                            .fillMaxWidth().height(42.dp),
                        shape = RoundedCornerShape(30.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkGreen
                        ),
                        contentPadding = PaddingValues(0.dp)
                    ) {

                        Text(
                            text = "Send",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = White
                        )
                    }

                    Spacer(modifier = Modifier.height(17.dp))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun ContactFieldLabel(
    title: String
) {

    Text(
        text = title,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        color = SecondaryText
    )
}

@Composable
private fun ContactTextField(
    value: String,
    onValueChange: (String) -> Unit, placeholder: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    keyboardType: KeyboardType = KeyboardType.Text
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        singleLine = singleLine,
        placeholder = {
            Text(
                text = placeholder,
                fontSize = 12.sp,
                color = LightGray
            )
        },
        textStyle = TextStyle(
            fontSize = 12.sp,
            color = MainBlack
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),
        shape = RoundedCornerShape(4.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = PrimaryGreen,
            unfocusedBorderColor = BorderGray,
            focusedContainerColor = White,
            unfocusedContainerColor = White,
            cursorColor = PrimaryGreen
        )
    )
}
