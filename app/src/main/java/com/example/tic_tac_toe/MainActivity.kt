package com.example.tic_tac_toe

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.core.view.isVisible
import java.io.Console

class MainActivity : AppCompatActivity() {
    private lateinit var txtCell1: TextView
    private lateinit var txtCell2: TextView
    private lateinit var txtCell3: TextView
    private lateinit var txtCell4: TextView
    private lateinit var txtCell5: TextView
    private lateinit var txtCell6: TextView
    private lateinit var txtCell7: TextView
    private lateinit var txtCell8: TextView
    private lateinit var txtCell9: TextView
    private lateinit var txtPlayerWins: TextView
    private lateinit var txtComputerWins: TextView
    private lateinit var txtDraws: TextView

    private lateinit var btnNewGame: Button
    private lateinit var btnPlayerGoesFirst: Button
    private lateinit var btnComputerGoesFirst: Button
    private lateinit var btnEasyComputer: Button
    private lateinit var btnHardComputer: Button
    private lateinit var btnChangeSettings: Button
    private lateinit var btnResetScores: Button

    private var playerX = true
    private var playerTurn = true
    private var playerFirst = true
    private var playerWins = 0
    private var computerWins = 0
    private var draws = 0
    private var computerEasy = true
    private var computerCellChosen = false
    private var firstGame = true
    private var winner = false
    private var cellsLeft = mutableListOf<Int>(1,2,3,4,5,6,7,8,9)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initApplication()
    }

    private fun initApplication() {
        txtCell1 = findViewById(R.id.textCell1)
        txtCell2 = findViewById(R.id.textCell2)
        txtCell3 = findViewById(R.id.textCell3)
        txtCell4 = findViewById(R.id.textCell4)
        txtCell5 = findViewById(R.id.textCell5)
        txtCell6 = findViewById(R.id.textCell6)
        txtCell7 = findViewById(R.id.textCell7)
        txtCell8 = findViewById(R.id.textCell8)
        txtCell9 = findViewById(R.id.textCell9)
        txtPlayerWins = findViewById(R.id.textPlayerWins)
        txtComputerWins = findViewById(R.id.textComputerWins)
        txtDraws = findViewById(R.id.textDraws)

        btnNewGame = findViewById(R.id.btnNewGame)
        btnPlayerGoesFirst = findViewById(R.id.btnPlayerGoesFirst)
        btnComputerGoesFirst = findViewById(R.id.btnComputerGoesFirst)
        btnEasyComputer = findViewById(R.id.btnEasyComputer)
        btnHardComputer = findViewById(R.id.btnHardComputer)
        btnChangeSettings = findViewById(R.id.btnChangeSettings)
        btnResetScores = findViewById(R.id.btnResetScores)

        playerSelectionButtonsEnabled(false)
        computerDifficultyButtonsEnabled(false)
        txtCellsEnabled(false)
        settingsAndResetButtonsEnabled(false)
    }

    fun btnNewGameOnClick(v: View) {
        if (firstGame){
            playerSelectionButtonsEnabled(true)
            firstGame = false
        } else {
            settingsAndResetButtonsEnabled(false)
            txtCellsReset()
            txtCellsEnabled(true)
            newGameState()
        }
        btnNewGame.isVisible = false
        if (!playerFirst) computerTurn()
    }

    fun btnChangeSettingsOnClick(v: View) {
        playerSelectionButtonsEnabled(true)
        settingsAndResetButtonsEnabled(false)
        newGameState()
        txtCellsReset()
        btnNewGame.isVisible = false
    }

    fun btnResetScoresOnClick(v: View) {
        playerWins = 0
        computerWins = 0
        draws = 0
        val playerWinsText = "Player Wins: 0"
        txtPlayerWins.text = playerWinsText
        val computerWinsText = "Computer Wins: 0"
        txtComputerWins.text = computerWinsText
        val drawsText = "Draws: 0"
        txtDraws.text = drawsText
        btnResetScores.isVisible = false
    }

    fun btnPlayerGoesFirstOnClick(v: View) {
        playerFirst = true
        playerSelectionButtonsEnabled(false)
        computerDifficultyButtonsEnabled(true)
    }

    fun btnComputerGoesFirstOnClick(v: View) {
        playerFirst = false
        playerSelectionButtonsEnabled(false)
        computerDifficultyButtonsEnabled(true)
    }

    fun btnEasyComputerOnClick(v: View) {
        computerEasy = true
        computerDifficultyButtonsEnabled(false)
        txtCellsEnabled(true)
        if (!playerFirst) computerTurn()
    }

    fun btnHardComputerOnClick(v: View) {
        computerEasy = false
        computerDifficultyButtonsEnabled(false)
        txtCellsEnabled(true)
        if (!playerFirst) computerTurn()
    }

    private fun playerSelectionButtonsEnabled(enabler: Boolean) {
        btnPlayerGoesFirst.isVisible = enabler
        btnComputerGoesFirst.isVisible = enabler
    }

    private fun computerDifficultyButtonsEnabled(enabler: Boolean) {
        btnEasyComputer.isVisible = enabler
        btnHardComputer.isVisible = enabler
    }

    private fun settingsAndResetButtonsEnabled(enabler: Boolean) {
        btnChangeSettings.isVisible = enabler
        btnResetScores.isVisible = enabler
    }

    private fun newGameState(){
        playerX = true
        computerCellChosen = false
        winner = false
    }

    private fun txtCellsEnabled(enabler: Boolean) {
        txtCell1.isEnabled = enabler
        txtCell2.isEnabled = enabler
        txtCell3.isEnabled = enabler
        txtCell4.isEnabled = enabler
        txtCell5.isEnabled = enabler
        txtCell6.isEnabled = enabler
        txtCell7.isEnabled = enabler
        txtCell8.isEnabled = enabler
        txtCell9.isEnabled = enabler
    }

    private fun txtCellsReset() {
        txtCell1.text = ""
        txtCell2.text = ""
        txtCell3.text = ""
        txtCell4.text = ""
        txtCell5.text = ""
        txtCell6.text = ""
        txtCell7.text = ""
        txtCell8.text = ""
        txtCell9.text = ""
    }

    private fun computerTurn() {
        if (cellsLeft.isEmpty() || btnNewGame.isVisible)
            return

        if(computerEasy){
            computerRandomSpot()
        }
        else {
            computerTurnHard()
        }
        ticTacToe()
        playerTurn = true
    }

    private fun computerRandomSpot(){
        when (cellsLeft.random()) {
            1 -> computerCell(txtCell1,1)
            2 -> computerCell(txtCell2,2)
            3 -> computerCell(txtCell3,3)
            4 -> computerCell(txtCell4,4)
            5 -> computerCell(txtCell5,5)
            6 -> computerCell(txtCell6,6)
            7 -> computerCell(txtCell7,7)
            8 -> computerCell(txtCell8,8)
            9 -> computerCell(txtCell9,9)
        }
    }

    private fun computerTurnHard(){
        if (txtCell5.text == "") {
            computerCell(txtCell5,5)
        } else {
            if (!playerFirst) {
                checkFor2InARow("X")
                checkFor2InARow("O")
            }
            else {
                checkFor2InARow("O")
                checkFor2InARow("X")
            }
            if (playerFirst && txtCell1.text != "" && txtCell5.text == "O" && txtCell9.text != "" ||
                playerFirst && txtCell3.text != "" && txtCell5.text == "O" && txtCell7.text != ""){
                computerCell(txtCell2,2)
            }
            else if (playerFirst && txtCell6.text != "" && txtCell5.text == "O" && txtCell8.text != "" ) computerCell(txtCell3,3)
            else if (txtCell1.text == "") computerCell(txtCell1,1)
            else if (txtCell3.text == "") computerCell(txtCell3,3)
            else if (txtCell7.text == "") computerCell(txtCell7,7)
            else if (txtCell9.text == "") computerCell(txtCell9,9)
            else computerRandomSpot()
        }
    }

    private fun computerCell(txtCell: TextView, cell: Int) {
        if (computerCellChosen)
            return

        txtCellOnClick(txtCell)
        subtractCellNumber(cell)
        computerCellChosen = true
    }

    private fun subtractCellNumber(cellNumber: Int){
        cellsLeft.remove(cellNumber)
        if (!winner && cellsLeft.isEmpty()) draw()
    }

    private fun txtCellOnClick(txtCell: TextView) {
        if (playerX){
            txtCell.text = "X"
        } else {
            txtCell.text = "O"
        }
        playerX = !playerX
        playerTurn = !playerTurn
    }

    private fun playerTurn(txtCell: TextView, cell: Int) {
        if (txtCell.text != "")
            return

        txtCellOnClick(txtCell)
        subtractCellNumber(cell)
        ticTacToe()
        computerCellChosen = false
        computerTurn()
    }

    fun txtCell1OnClick(v: View) {
        playerTurn(txtCell1, 1)
    }

    fun txtCell2OnClick(v: View) {
        playerTurn(txtCell2, 2)
    }

    fun txtCell3OnClick(v: View) {
        playerTurn(txtCell3, 3)
    }

    fun txtCell4OnClick(v: View) {
        playerTurn(txtCell4, 4)
    }

    fun txtCell5OnClick(v: View) {
        playerTurn(txtCell5, 5)
    }

    fun txtCell6OnClick(v: View) {
        playerTurn(txtCell6, 6)
    }

    fun txtCell7OnClick(v: View) {
        playerTurn(txtCell7, 7)
    }

    fun txtCell8OnClick(v: View) {
        playerTurn(txtCell8, 8)
    }

    fun txtCell9OnClick(v: View) {
        playerTurn(txtCell9, 9)
    }

    private fun ticTacToe() {
        checkFor3inARow("X")
        checkFor3inARow("O")
    }
    private fun checkFor3inARow(value: String) {
        if (
        //Horizontal Wins
            txtCell1.text == value && txtCell2.text == value && txtCell3.text == value ||
            txtCell4.text == value && txtCell5.text == value && txtCell6.text == value ||
            txtCell7.text == value && txtCell8.text == value && txtCell9.text == value ||
        //Vertical Wins
            txtCell1.text == value && txtCell4.text == value && txtCell7.text == value ||
            txtCell2.text == value && txtCell5.text == value && txtCell8.text == value ||
            txtCell3.text == value && txtCell6.text == value && txtCell9.text == value ||
        //Diagonal Wins
            txtCell1.text == value && txtCell5.text == value && txtCell9.text == value ||
            txtCell3.text == value && txtCell5.text == value && txtCell7.text == value
            ){
            winner(value)
        }
    }

    private fun checkFor2InARow(value: String) {
        //Cell 1 Block or Win
        if (txtCell1.text == "" && txtCell2.text == value && txtCell3.text == value ||
            txtCell1.text == "" && txtCell4.text == value && txtCell7.text == value ||
            txtCell1.text == "" && txtCell5.text == value && txtCell9.text == value ){
            computerCell(txtCell1,1)
        }
        //Cell 2 Block or Win
        if (txtCell2.text == "" && txtCell1.text == value && txtCell3.text == value ||
            txtCell2.text == "" && txtCell5.text == value && txtCell8.text == value ){
            computerCell(txtCell2,2)
        }
        //Cell 3 Block or Win
        if (txtCell3.text == "" && txtCell1.text == value && txtCell2.text == value ||
            txtCell3.text == "" && txtCell6.text == value && txtCell9.text == value ||
            txtCell3.text == "" && txtCell5.text == value && txtCell7.text == value ){
            computerCell(txtCell3,3)
        }
        //Cell 4 Block or Win
        if (txtCell4.text == "" && txtCell1.text == value && txtCell7.text == value ||
            txtCell4.text == "" && txtCell5.text == value && txtCell6.text == value ){
            computerCell(txtCell4,4)
        }
        //Cell 6 Block or Win
        if (txtCell6.text == "" && txtCell3.text == value && txtCell9.text == value ||
            txtCell6.text == "" && txtCell4.text == value && txtCell5.text == value ){
            computerCell(txtCell6,6)
        }
        //Cell 7 Block or Win
        if (txtCell7.text == "" && txtCell1.text == value && txtCell4.text == value ||
            txtCell7.text == "" && txtCell3.text == value && txtCell5.text == value ||
            txtCell7.text == "" && txtCell8.text == value && txtCell9.text == value ){
            computerCell(txtCell7,7)
        }
        //Cell 8 Block or Win
        if (txtCell8.text == "" && txtCell2.text == value && txtCell5.text == value ||
            txtCell8.text == "" && txtCell7.text == value && txtCell9.text == value ){
            computerCell(txtCell8,8)
        }
        //Cell 9 Block or Win
        if (txtCell9.text == "" && txtCell1.text == value && txtCell5.text == value ||
            txtCell9.text == "" && txtCell3.text == value && txtCell6.text == value ||
            txtCell9.text == "" && txtCell7.text == value && txtCell8.text == value ){
            computerCell(txtCell9,9)
        }
    }

    private fun winner(value: String) {
        if (value == "X" && playerFirst || value == "O" && !playerFirst) {
            playerVictorious()
        }
        if (value == "X" && !playerFirst || value == "O" && playerFirst) {
            computerVictorious()
        }
    }

    private fun playerVictorious() {
        winner = true
        playerWins ++
        val playerWinsText = "Player Wins: $playerWins"
        txtPlayerWins.text = playerWinsText
        gameOver()
    }
    private fun computerVictorious() {
        winner = true
        computerWins ++
        val computerWinsText = "Computer Wins: $computerWins"
        txtComputerWins.text = computerWinsText
        gameOver()
    }

    private fun draw() {
        draws ++
        val drawsText = "Draws: $draws"
        txtDraws.text = drawsText
        gameOver()
    }

    private fun gameOver() {
        btnNewGame.isVisible = true
        settingsAndResetButtonsEnabled(true)
        txtCellsEnabled(false)
        cellsLeft = mutableListOf<Int>(1,2,3,4,5,6,7,8,9)
    }
}