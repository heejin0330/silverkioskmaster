package com.example.silverkioskmaster.ui

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import com.example.silverkioskmaster.R
import com.example.silverkioskmaster.QuizManager

class QuizDialogFragment : DialogFragment() {

    // 퀴즈 결과(정답 여부)를 전달하기 위한 콜백 인터페이스
    interface QuizResultListener {
        fun onQuizResult(isCorrect: Boolean)
    }

    private var listener: QuizResultListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        // 액티비티가 인터페이스를 구현했는지 확인
        if (context is QuizResultListener) {
            listener = context
        } else {
            throw RuntimeException("$context must implement QuizResultListener")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
        return inflater.inflate(R.layout.dialog_quiz, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val questionTextView = view.findViewById<TextView>(R.id.quizQuestionTextView)
        val buttonO = view.findViewById<Button>(R.id.buttonO)
        val buttonX = view.findViewById<Button>(R.id.buttonX)

        val quiz = QuizManager.getRandomQuiz()
        questionTextView.text = quiz.question

        buttonO.setOnClickListener {
            val isCorrect = (quiz.answer == true)
            listener?.onQuizResult(isCorrect)
            dismiss()
        }

        buttonX.setOnClickListener {
            val isCorrect = (quiz.answer == false)
            listener?.onQuizResult(isCorrect)
            dismiss()
        }
        
        isCancelable = false
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }
}
