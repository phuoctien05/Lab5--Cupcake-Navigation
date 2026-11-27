package com.example.cupcake.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.example.cupcake.R
import com.example.cupcake.data.DataSource
import com.example.cupcake.ui.theme.CupcakeTheme

@Composable
fun StartOrderScreen(
    quantityOptions: List<Pair<Int, Int>>,
    onNextButtonClicked: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(
            modifier = Modifier.height(
                dimensionResource(R.dimen.padding_medium)
            )
        )

        Image(
            painter = painterResource(R.drawable.cupcake),
            contentDescription = null,
            modifier = Modifier.size(150.dp)
        )

        Spacer(
            modifier = Modifier.height(
                dimensionResource(R.dimen.padding_medium)
            )
        )

        Text(
            text = stringResource(R.string.order_cupcakes),
        )

        Spacer(
            modifier = Modifier.height(
                dimensionResource(R.dimen.padding_medium)
            )
        )

        quantityOptions.forEach { item ->

            SelectQuantityButton(
                labelResourceId = item.first,
                onClick = {
                    onNextButtonClicked(item.second)
                }
            )
        }
    }
}

@Composable
fun SelectQuantityButton(
    labelResourceId: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = dimensionResource(
                    R.dimen.padding_medium
                ),
                vertical = dimensionResource(
                    R.dimen.padding_small
                )
            )
    ) {
        Text(
            text = stringResource(labelResourceId)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StartOrderPreview() {
    CupcakeTheme {
        StartOrderScreen(
            quantityOptions = DataSource.quantityOptions,
            onNextButtonClicked = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    dimensionResource(R.dimen.padding_medium)
                )
        )
    }
}