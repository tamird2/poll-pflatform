import {useEffect, useRef, useState} from "react";
import {useParams} from "react-router";
import * as PollProjectApi from "../api/PollProjectApi.js";

export default function PollDetailPage() {
    const {pollId} = useParams();
    const [poll, setPoll] = useState(undefined);
    const inviteUsername = useRef(undefined);

    useEffect(() => {
        PollProjectApi.getPoll(pollId).then(result => setPoll(result));
    }, []);

    async function invite() {
        await PollProjectApi.inviteToPoll(pollId, [inviteUsername.current.value]);
    }

    if (!poll) return <p>Loading...</p>;

    return <>
        <h2>{poll.title}</h2>
        <p>{poll.description}</p>
        <p>Due: {poll.dueDate}</p>
        <p>Status: {poll.status}</p>
        <h5>Questions</h5>
        <table className="table table-striped table-borderless">
            <thead><tr>
                <th>Question</th>
                <th>Type</th>
            </tr></thead>
            <tbody>{poll.questions.map(q =>
                <tr key={q.questionId}>
                    <td>{q.questionString}</td>
                    <td>{q.questionType}</td>
                </tr>
            )}</tbody>
        </table>
        {poll.status !== "FINISHED" && <>
            <h5>Invite User</h5>
            <div className="row mb-sm-3">
                <label className="col-sm-3 col-form-label text-end" htmlFor="invite">Username:</label>
                <div className="col-sm-9">
                    <input id="invite" className="form-control" placeholder="Username" ref={inviteUsername}/>
                </div>
            </div>
            <button className="btn btn-primary" onClick={invite}>Invite</button>
        </>}
    </>;
}