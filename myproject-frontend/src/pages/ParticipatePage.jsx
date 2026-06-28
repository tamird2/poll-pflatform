import {useEffect, useState} from "react";
import {useNavigate, useParams} from "react-router";
import * as PollProjectApi from "../api/PollProjectApi.js";

export default function ParticipatePage() {
    const {pollId} = useParams();
    const navigate = useNavigate();
    const [poll, setPoll] = useState(undefined);
    const [answers, setAnswers] = useState([]);

    useEffect(() => {
        PollProjectApi.getPoll(pollId).then(result => {
            setPoll(result);
            setAnswers(result.questions.map(q => ({
                questionId: q.questionId,
                stringAnswer: "",
                intAnswer: 1,
                boolAnswer: false,
                dateAnswer: ""
            })));
        });
    }, []);

    function updateAnswer(index, field, value) {
        const updatedAnswers = answers.map((answer, i) => {
            if (i === index) {
                return {
                    questionId: answer.questionId,
                    stringAnswer: field === "stringAnswer" ? value : answer.stringAnswer,
                    intAnswer: field === "intAnswer" ? value : answer.intAnswer,
                    boolAnswer: field === "boolAnswer" ? value : answer.boolAnswer,
                    dateAnswer: field === "dateAnswer" ? value : answer.dateAnswer
                };
            } else {
                return answer;
            }
        });
        setAnswers(updatedAnswers);
    }


    async function submit() {
        await PollProjectApi.participate(pollId, answers);
        navigate("/polls");
    }

    if (!poll) return <p>Loading...</p>;

    return <>
        <h2>{poll.title}</h2>
        <p>{poll.description}</p>
        {poll.questions.map((q, i) =>
            <div key={q.questionId} className="mb-3">
                <label className="form-label"><strong>{q.questionString}</strong></label>
                {q.questionType === "STRING_QUESTION" &&
                    <input className="form-control" value={answers[i]?.stringAnswer}
                           onChange={e => updateAnswer(i, "stringAnswer", e.target.value)}/>}
                {q.questionType === "BOOL_QUESTION" &&
                    <select className="form-select" value={answers[i]?.boolAnswer}
                            onChange={e => updateAnswer(i, "boolAnswer", e.target.value === "true")}>
                        <option value="true">Yes</option>
                        <option value="false">No</option>
                    </select>}
                {q.questionType === "INT_QUESTION" &&
                    <select className="form-select" value={answers[i]?.intAnswer}
                            onChange={e => updateAnswer(i, "intAnswer", parseInt(e.target.value))}>
                        <option value="1">1</option>
                        <option value="2">2</option>
                        <option value="3">3</option>
                        <option value="4">4</option>
                        <option value="5">5</option>
                    </select>}
                {q.questionType === "DATE_QUESTION" &&
                    <input className="form-control" type="date" value={answers[i]?.dateAnswer}
                           onChange={e => updateAnswer(i, "dateAnswer", e.target.value)}/>}
            </div>
        )}
        <button className="btn btn-primary" onClick={submit}>Submit</button>
    </>;
}