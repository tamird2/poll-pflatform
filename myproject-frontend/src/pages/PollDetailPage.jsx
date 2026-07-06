import {useEffect, useRef, useState} from "react";
import {useParams} from "react-router";
import * as PollProjectApi from "../api/PollProjectApi.js";
import {currentAuth} from "../context/AuthContextProvider.jsx";

export default function PollDetailPage() {
    const {pollId} = useParams();
    const [poll, setPoll] = useState(undefined);
    const inviteUsername = useRef(undefined);
    const editTitle = useRef(undefined);
    const editDescription = useRef(undefined);
    const editDueDate = useRef(undefined);

    useEffect(() => {
        PollProjectApi.getPoll(pollId).then(result => setPoll(result));
    }, []);

    async function invite() {
        await PollProjectApi.inviteToPoll(pollId, [inviteUsername.current.value]);
    }

    async function update() {
        await PollProjectApi.updatePoll(pollId, {
            title: editTitle.current.value,
            description: editDescription.current.value,
            dueDate: editDueDate.current.value
        });
        PollProjectApi.getPoll(pollId).then(result => setPoll(result));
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
        {poll.creatorName === currentAuth().name && poll.status !== "FINISHED" && <>
            <h5>Edit Poll</h5>
            <div className="row mb-sm-3">
                <label className="col-sm-3 col-form-label text-end" htmlFor="title">Title:</label>
                <div className="col-sm-9">
                    <input id="title" className="form-control" defaultValue={poll.title} ref={editTitle}/>
                </div>
            </div>
            <div className="row mb-sm-3">
                <label className="col-sm-3 col-form-label text-end" htmlFor="description">Description:</label>
                <div className="col-sm-9">
                    <input id="description" className="form-control" defaultValue={poll.description} ref={editDescription}/>
                </div>
            </div>
            <div className="row mb-sm-3">
                <label className="col-sm-3 col-form-label text-end" htmlFor="dueDate">Due Date:</label>
                <div className="col-sm-9">
                    <input id="dueDate" type="date" className="form-control" defaultValue={poll.dueDate} ref={editDueDate}/>
                </div>
            </div>
            <button className="btn btn-primary mb-3" onClick={update}>Save Changes</button>
        </>}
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