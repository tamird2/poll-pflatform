import {useRef, useState} from "react";
import {useNavigate} from "react-router";
import * as PollProjectApi from "../api/PollProjectApi.js";

export default function CreatePollPage() {
    const navigate = useNavigate();
    const title = useRef(undefined);
    const description = useRef(undefined);
    const dueDate = useRef(undefined);
    const [questions, setQuestions] = useState([]);
    const [anonymous, setAnonymous] = useState(false);

    function addQuestion() {
        setQuestions([...questions, {questionString: "", questionType: "STRING_QUESTION"}]);
    }

    function updateQuestion(index, field, value) {
        setQuestions(questions.map((q, i) => i === index ? {...q, [field]: value} : q));
    }

    function removeQuestion(index) {
        setQuestions(questions.filter((_, i) => i !== index));
    }

    async function createPoll() {
        await PollProjectApi.createPoll({
            title: title.current.value,
            description: description.current.value,
            dueDate: dueDate.current.value,
            questions,
            anonymous
        });
        navigate("/polls/created");
    }

    return <>
        <h2>Create Poll</h2>
        <div className="row mb-sm-3">
            <label className="col-sm-3 col-form-label text-end" htmlFor="title">Title:</label>
            <div className="col-sm-9">
                <input id="title" className="form-control" placeholder="Poll title" ref={title}/>
            </div>
        </div>
        <div className="row mb-sm-3">
            <label className="col-sm-3 col-form-label text-end" htmlFor="description">Description:</label>
            <div className="col-sm-9">
                <input id="description" className="form-control" placeholder="Description" ref={description}/>
            </div>
        </div>
        <div className="row mb-sm-3">
            <label className="col-sm-3 col-form-label text-end" htmlFor="dueDate">Due Date:</label>
            <div className="col-sm-9">
                <input id="dueDate" className="form-control" type="date" ref={dueDate}/>
            </div>
        </div>
        <div className="form-check mb-sm-3">
            <input id="anonymous" className="form-check-input" type="checkbox"
                   onChange={e => setAnonymous(e.target.checked)}/>
            <label className="form-check-label" htmlFor="anonymous">Anonymous poll</label>
        </div>
        <h4>Questions</h4>
        {questions.map((q, i) =>
            <div key={i} className="row mb-2">
                <div className="col-sm-5">
                    <input className="form-control" placeholder="Question"
                           value={q.questionString}
                           onChange={e => updateQuestion(i, "questionString", e.target.value)}/>
                </div>
                <div className="col-sm-4">
                    <select className="form-select"
                            value={q.questionType}
                            onChange={e => updateQuestion(i, "questionType", e.target.value)}>
                        <option value="STRING_QUESTION">Text</option>
                        <option value="BOOL_QUESTION">Yes/No</option>
                        <option value="INT_QUESTION">Scale 1-5</option>
                        <option value="DATE_QUESTION">Date</option>
                    </select>
                </div>
                <div className="col-sm-3">
                    <button className="btn btn-danger" onClick={() => removeQuestion(i)}>Remove</button>
                </div>
            </div>
        )}
        <button className="btn btn-secondary me-2" onClick={addQuestion}>Add Question</button>
        <button className="btn btn-primary" onClick={createPoll}>Create Poll</button>
    </>;
}