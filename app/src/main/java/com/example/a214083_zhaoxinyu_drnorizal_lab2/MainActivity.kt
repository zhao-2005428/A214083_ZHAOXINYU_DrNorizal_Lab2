package com.example.a214083_zhaoxinyu_drnorizal_lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a214083_zhaoxinyu_drnorizal_lab2.ui.theme.A214083_ZHAOXINYU_DrNorizal_Lab2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            A214083_ZHAOXINYU_DrNorizal_Lab2Theme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var submittedQuery by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    // 全局背景：深灰色
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF212121))
    ) {
        // --- 1. 顶部区域 (Lab 2 交互升级版) ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1A1A1A))
                .padding(16.dp)
        ) {
            // 标题与通知图标
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "LearnSphere",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFF9800) // 暖橙色标题
                    )
                    // 满足 Lab 2 要求：学号在屏幕上清晰可见
                    Text(
                        text = "Matric: A214083",
                        fontSize = 12.sp,
                        color = Color(0xFFAAAAAA)
                    )
                }
                Image(
                    painter = painterResource(id = R.drawable.baseline_circle_notifications_28),
                    contentDescription = "Notification",
                    modifier = Modifier.size(24.dp),
                    colorFilter = ColorFilter.tint(Color(0xFFFF9800))
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 交互区：TextField 和 Search Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text("Search flashcards...", color = Color(0xFF888888), fontSize = 14.sp)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFF323232),
                        unfocusedContainerColor = Color(0xFF323232),
                        focusedTextColor = Color(0xFFE0E0E0),
                        unfocusedTextColor = Color(0xFFE0E0E0),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        // 核心验证逻辑 (Validation Check)
                        if (searchQuery.isBlank()) {
                            errorMessage = "Please enter something!"
                            submittedQuery = ""
                        } else {
                            errorMessage = ""
                            submittedQuery = searchQuery
                        }
                    },
                    modifier = Modifier.height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800))
                ) {
                    Text("Search", color = Color(0xFF212121), fontWeight = FontWeight.Bold)
                }
            }

            // 动态 UI 显示区：根据状态显示报错或结果
            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 12.dp)
                )
            } else if (submittedQuery.isNotEmpty()) {
                Text(
                    text = "Showing results for: $submittedQuery",
                    color = Color(0xFFFF9800),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }

        // --- 2. 核心内容区 (卡片与网格) ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(16.dp)
        ) {
            Text(
                text = "Getting Started",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFE0E0E0),
                modifier = Modifier.padding(bottom = 12.dp)
            )
            WideActionCard(
                title = "Create Your Own Vocabulary Card Learning Set",
                iconResId = R.drawable.create_svgrepo_com
            )
            Spacer(modifier = Modifier.height(8.dp))
            WideActionCard(
                title = "Search for Learning Materials",
                iconResId = R.drawable.outline_search_24
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Browse by Subject",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFE0E0E0),
                modifier = Modifier.padding(bottom = 12.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GridSubjectCard(
                    title = "Literacy",
                    iconResId = R.drawable.literacy_3_svgrepo_com,
                    modifier = Modifier.weight(1f)
                )
                GridSubjectCard(
                    title = "Science",
                    iconResId = R.drawable.science_book_open_book_svgrepo_com,
                    modifier = Modifier.weight(1f)
                )
                GridSubjectCard(
                    title = "Arts",
                    iconResId = R.drawable.arts_and_crafts_svgrepo_com,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GridSubjectCard(
                    title = "Math",
                    iconResId = R.drawable.maths_technology_svgrepo_com,
                    modifier = Modifier.weight(1f)
                )
                GridSubjectCard(
                    title = "Social Science",
                    iconResId = R.drawable.social_sciences_faculty_svgrepo_com,
                    modifier = Modifier.weight(1f)
                )
                Box(modifier = Modifier.weight(1f))
            }
        }

        // --- 3. 底部导航栏 ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1A1A1A))
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            NavButton(iconResId = R.drawable.outline_home_26, label = "Home")
            NavButton(
                iconResId = R.drawable.office_idea_bulb_solution_business_2_svgrepo_com,
                label = "Solutions"
            )
            NavButton(iconResId = R.drawable.outline_post_add_27, label = "Add")
            NavButton(iconResId = R.drawable.outline_local_library_29, label = "Library")
            NavButton(iconResId = R.drawable.outline_person_25, label = "Profile")
        }
    }
}

@Composable
fun WideActionCard(title: String, iconResId: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF323232), shape = RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = iconResId),
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                colorFilter = ColorFilter.tint(Color(0xFFE0E0E0))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFE0E0E0)
            )
        }
    }
}

@Composable
fun GridSubjectCard(title: String, iconResId: Int, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(Color(0xFF323232), shape = RoundedCornerShape(12.dp))
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = iconResId),
                contentDescription = title,
                modifier = Modifier.size(40.dp),
                colorFilter = ColorFilter.tint(Color(0xFFE0E0E0))
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFFE0E0E0)
            )
        }
    }
}

@Composable
fun NavButton(iconResId: Int, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(id = iconResId),
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            colorFilter = ColorFilter.tint(Color(0xFFE0E0E0))
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            fontSize = 10.sp,
            color = Color(0xFFFF9800)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    A214083_ZHAOXINYU_DrNorizal_Lab2Theme {
        MainScreen()
    }
}