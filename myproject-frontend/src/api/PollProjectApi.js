import {currentAuth} from "../context/AuthContextProvider.jsx";

const ROOT = window.location.protocol + "//" + window.location.hostname + ":8080";

let errorHandler = null;

export function registerErrorHandler(handler) {
    errorHandler = handler;
}

// Users
export async function logIn(credentials) {
    return apiFetch(ROOT + "/users/current",
        {headers: authorizedAs(credentials)});
}

export async function registerUser(user) {
    return apiFetch(ROOT + "/users",
        {method: "POST", headers: json(), body: JSON.stringify(user)});
}

export async function getUsers() {
    return apiFetch(ROOT + "/users",
        {headers: authorized()});
}

export async function deleteUser(name) {
    return apiFetch(ROOT + "/users/" + name,
        {method: "DELETE", headers: authorized()});
}

// Polls
export async function getInvitedPolls() {
    return apiFetch(ROOT + "/polls",
        {headers: authorized()});
}

export async function getCreatedPolls() {
    return apiFetch(ROOT + "/polls/created",
        {headers: authorized()});
}

export async function getPoll(pollId) {
    return apiFetch(ROOT + "/polls/" + pollId,
        {headers: authorized()});
}

export async function createPoll(poll) {
    return apiFetch(ROOT + "/polls",
        {method: "POST", headers: authorizedJson(), body: JSON.stringify(poll)});
}

export async function updatePoll(pollId, poll) {
    return apiFetch(ROOT + "/polls/" + pollId,
        {method: "PUT", headers: authorizedJson(), body: JSON.stringify(poll)});
}

export async function deletePoll(pollId) {
    return apiFetch(ROOT + "/polls/" + pollId,
        {method: "DELETE", headers: authorized()});
}

export async function inviteToPoll(pollId, userNames) {
    return apiFetch(ROOT + "/polls/" + pollId + "/invite",
        {method: "POST", headers: authorizedJson(), body: JSON.stringify({userNames})});
}

export async function finishPoll(pollId) {
    return apiFetch(ROOT + "/polls/" + pollId + "/finish",
        {method: "POST", headers: authorized()});
}

export async function participate(pollId, answers) {
    return apiFetch(ROOT + "/polls/" + pollId + "/participate",
        {method: "POST", headers: authorizedJson(), body: JSON.stringify({pollId, answers})});
}

export async function getResults(pollId) {
    return apiFetch(ROOT + "/polls/" + pollId + "/results",
        {headers: authorized()});
}

export async function getAggregate(pollId) {
    return apiFetch(ROOT + "/polls/" + pollId + "/aggregate",
        {headers: authorized()});
}

// Helpers
function json() {
    return {"Content-Type": "application/json"}
}

function authorized() {
    return authorizedAs(currentAuth());
}

function authorizedJson() {
    return {...authorized(), ...json()};
}

function authorizedAs(auth) {
    return {"Authorization": "Basic " + btoa(auth.name + ":" + auth.password)};
}

async function apiFetch(url, options) {
    try {
        const response = await fetch(url, options);
        if (!response.ok) {
            await extractError(response);
        }
        try {
            return await response.json();
        } catch {
            return {};
        }
    } catch (e) {
        console.error(e);
        if (errorHandler) {
            errorHandler(e.message);
        }
        throw e;
    }
}

async function extractError(response) {
    let message = response.status + " " + response.message;
    try {
        const serverError = await response.json();
        message = serverError.message;
    } catch {
    }
    throw new Error(message);
}