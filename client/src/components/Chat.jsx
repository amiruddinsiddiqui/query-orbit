import axios from 'axios';
import { useState } from 'react'

const Chat = () => {
    const [message, setMessage] = useState('')
    const [messages, setMessages] = useState([]); // store chat history

    const submitHandler = async (elem) => {
        elem.preventDefault()
        if(!message.trim()) return;

        // add user's message immediately
        const newMessages = [...messages, { sender: "user", text: message }];
        setMessages(newMessages);
        setMessage("");

        try{
            const res = await axios.post(
                "http://localhost:8080/api/query", 
                {text : message}, 
                {
                    headers:{ "Content-Type": "application/json"}
                }
            )
            const text  = await res.data;
            setMessages((prev) => [...prev, { sender: "bot", text}])
            // console.log(text)
        } catch(err){
            setMessages((prev) => [
                ...prev,
                {
                    sender: "bot",
                    text: "Error: Something wentt wrong.."
                }
            ])
        }
    }



    return (
    <div className="relative h-full w-[46%] p-4">
      <div className="flex flex-col h-full w-full bg-[rgba(35,53,85,0.5)] backdrop-blur-md border border-white/10 rounded-2xl text-white">

        {/* Messages area */}
        <div className="flex-1 overflow-y-auto p-4 space-y-3">
          {messages.map((msg, i) => (
            <div
              key={i}
              className={`w-fit max-w-[80%] px-4 py-2 rounded-xl ${
                msg.sender === "user"
                  ? "bg-cyan-700 self-end ml-auto"
                  : "bg-[#1c2e4a] self-start"
              }`}
            >
              {msg.text}
            </div>
          ))}
        </div>

        <form
          onSubmit={submitHandler}
          className="flex items-center gap-2 p-4 border-t border-white/10"
        >
          <input
            type="text"
            placeholder="Chat with doc"
            value={message}
            onChange={(e) => setMessage(e.target.value)}
            className="flex-1 bg-transparent border border-white/20 rounded-lg px-3 py-2 text-white outline-none"
          />
          <button
            type="submit"
            className="bg-cyan-700 hover:bg-cyan-800 active:bg-cyan-950 px-4 py-2 rounded-lg"
          >
            Send
          </button>
        </form>

      </div>
    </div>
  );
}

export default Chat 
