package com.example.myfirstproject

class Exceptions {

    class ToastException : Exception("Toast Exception occurred!")

    class SnackbarException : Exception("Snackbar Exception occurred!")

    class ResetException : Exception("Reset Exception occurred!")
}