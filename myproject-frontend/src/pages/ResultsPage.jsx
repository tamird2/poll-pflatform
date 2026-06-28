import {useEffect, useState} from "react";
import {useParams} from "react-router";
import * as PollProjectApi from "../api/PollProjectApi.js";

export default function ResultsPage() {
    const {pollId} = useParams();
    const [results, setResults] = useState(undefined);
    const [aggregate, setAggregate] = useState(undefined);

    useEffect(() => {
        PollProjectApi.getResults(pollId).then(result => setResults(result));
        PollProjectApi.getAggregate(pollId).then(result => setAggregate(result));
    }, []);

    if (!results || !aggregate) return <p>Loading...</p>;

    return <>
        <h2>Poll Results</h2>
        <h4>Individual Answers</h4>
        {results.participantAnswers.map(p =>
            <div key={p.participantName} className="mb-4">
                <h5>{p.participantName}</h5>
                <table className="table table-striped table-borderless">
                    <thead><tr>
                        <th>Question</th>
                        <th>Answer</th>
                    </tr></thead>
                    <tbody>{p.answers.map(a =>
                        <tr key={a.answerId}>
                            <td>{aggregate.questionResults.find(q => q.questionId === a.questionId)?.questionString}</td>
                            <td>{a.stringAnswer || a.intAnswer || String(a.boolAnswer) || a.dateAnswer}</td>
                        </tr>
                    )}</tbody>
                </table>
            </div>
        )}
        <h4>Aggregate Results</h4>
        <table className="table table-striped table-borderless">
            <thead><tr>
                <th>Question</th>
                <th>Result</th>
            </tr></thead>
            <tbody>{aggregate.questionResults.map(q =>
                <tr key={q.questionId}>
                    <td>{q.questionString}</td>
                    <td>
                        {q.questionType === "BOOL_QUESTION" && <>Yes: {q.yesCount} / No: {q.noCount}</>}
                        {q.questionType === "INT_QUESTION" && <>Average: {q.average.toFixed(2)}</>}
                    </td>
                </tr>
            )}</tbody>
        </table>
    </>;
}