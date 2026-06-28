import {useEffect, useState} from "react";
import {useNavigate} from "react-router";
import * as PollProjectApi from "../api/PollProjectApi.js";

export default function CreatedPollsPage() {
    const [polls, setPolls] = useState([]);
    const navigate = useNavigate();

    useEffect(() => {
        PollProjectApi.getCreatedPolls().then(result => setPolls(result));
    }, []);

    async function deletePoll(pollId) {
        await PollProjectApi.deletePoll(pollId);
        setPolls(polls.filter(p => p.id !== pollId));
    }

    async function finishPoll(pollId) {
        await PollProjectApi.finishPoll(pollId);
        setPolls(polls.map(p => p.id === pollId ? {...p, status: "FINISHED"} : p));
    }

    return <>
        <h2>Created Polls</h2>
        <button className="btn btn-primary mb-3" onClick={() => navigate("/polls/create")}>Create New Poll</button>
        <table className="table table-striped table-borderless">
            <thead><tr>
                <th>Title</th>
                <th>Due Date</th>
                <th>Status</th>
                <th>Actions</th>
            </tr></thead>
            <tbody>{polls.map(p =>
                <tr key={p.id}>
                    <td>{p.title}</td>
                    <td>{p.dueDate}</td>
                    <td>{p.status}</td>
                    <td>
                        <button className="btn btn-sm btn-info me-1" onClick={() => navigate("/polls/" + p.id)}>View</button>
                        {p.status !== "FINISHED" &&
                            <button className="btn btn-sm btn-warning me-1" onClick={() => finishPoll(p.id)}>Finish</button>}
                        {p.status === "FINISHED" &&
                            <button className="btn btn-sm btn-success me-1" onClick={() => navigate("/polls/" + p.id + "/results")}>Results</button>}
                        <button className="btn btn-sm btn-danger" onClick={() => deletePoll(p.id)}>Delete</button>
                    </td>
                </tr>
            )}</tbody>
        </table>
    </>;
}