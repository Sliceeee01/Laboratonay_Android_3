package com.spiridonova.laboratonay_android_3
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.spiridonova.laboratonay_android_3.ui.theme.Laboratonay_Android_3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Laboratonay_Android_3Theme {
                GreetingImage(
                    stringResource(R.string.king_message_text)
                    , from = "From King" +
                            "Arthur",
                    modifier = Modifier.padding(all=8.dp))
                }
            }
        }
    }

class Greeting(name: String, modifier: Modifier) {

}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Surface  (color =  Color.Green){
//        Text(
//            text = "Hi, my name is $name!",
//            modifier = modifier.padding(24.dp)
//        )
//    }
//}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Laboratonay_Android_3Theme {
        GreetingImage(
            stringResource(R.string.king_message_text) ,
            from = stringResource(id = R.string.from_king_arthur),
            modifier = Modifier.padding(all=8.dp))
    }
}
@Composable
fun GreetingText(message:String, from: String,  modifier: Modifier = Modifier){

    Column (verticalArrangement = Arrangement.Top,
        modifier = modifier
//            .border(
//                width = 2.dp,
//                color = Color.White,
//                shape = Outline.RoundedCornerShape(12.dp)
//            )
          ) {
        Text(
            text = message,
            fontSize = 20.sp,
            lineHeight = 40.sp,
            textAlign = TextAlign.Center,
            color = Color.White
        )
        Text(
            text = from,
            fontSize = 24.sp,
            color = Color.White,
            modifier = Modifier
                .padding(all = 16.dp)
                .align(alignment = Alignment.End)

        )
    }}
@Composable
fun GreetingImage(message: String, from: String,modifier: Modifier = Modifier){
    val image = painterResource(R.drawable.resource__)
    Image(
        painter = image,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize(),

    )
    GreetingText(
        from = message,
        message = from,
        modifier = Modifier
            .fillMaxSize()
            .padding(all=8.dp)
    )
}
