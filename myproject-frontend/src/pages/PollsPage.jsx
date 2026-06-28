import {useEffect, useState} from "react";
import {useNavigate} from "react-router";
import * as PollProjectApi from "../api/PollProjectApi.js";

export default function PollsPage() {
    const [polls, setPolls] = useState([]);
    const navigate = useNavigate();

    useEffect(() => {
        PollProjectApi.getInvitedPolls().then(result => setPolls(result));
    }, []);

    return <>
        <h2>My Invited Polls</h2>
        <table className="table table-striped table-borderless">
            <thead><tr>
                <th>Title</th>
                <th>Due Date</th>
                <th>Questions</th>
                <th>Actions</th>
            </tr></thead>
            <tbody>{polls.map(p =>
                <tr key={p.id}>
                    <td>{p.title}</td>
                    <td>{p.dueDate}</td>
                    <td>{p.questionCount}</td>
                    <td><button className="btn btn-primary btn-sm"
                                onClick={() => navigate("/participate/" + p.id)}>Participate</button></td>
                </tr>
            )}</tbody>
        </table>
    </>;
}