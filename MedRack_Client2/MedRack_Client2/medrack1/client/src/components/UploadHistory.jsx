import PropTypes from "prop-types";
import { Clock, FileText, Link2 } from "lucide-react";

const UploadHistory = ({ history }) => {
  if (!history || history.length === 0)
    return (
      <div className="text-center text-gray-400 py-8">
        <Clock className="mx-auto mb-2 h-8 w-8" />
        <span>No uploads yet.</span>
      </div>
    );

  return (
    <div>
      <h3 className="text-xl font-semibold text-gray-800 mb-4 flex items-center gap-2">
        <FileText className="h-5 w-5 text-blue-500" />
        Upload History
      </h3>
      <div className="overflow-x-auto">
        <table className="min-w-full bg-white rounded-lg shadow border border-gray-100">
          <thead>
            <tr className="bg-gray-50 text-gray-600 text-sm">
              <th className="py-3 px-4 text-left">File</th>
              <th className="py-3 px-4 text-left">Size</th>
              <th className="py-3 px-4 text-left">Uploaded</th>
              <th className="py-3 px-4 text-left">Gateway</th>
            </tr>
          </thead>
          <tbody>
            {history.map((item) => (
              <tr
                key={item.id || item.cid}
                className="border-t border-gray-100 hover:bg-blue-50 transition"
              >
                <td className="py-2 px-4 font-medium text-gray-700">
                  {item.fileName}
                </td>
                <td className="py-2 px-4 text-gray-600">
                  {item.size ? (
                    <span>
                      {item.size < 1024
                        ? `${item.size} B`
                        : item.size < 1024 * 1024
                        ? `${(item.size / 1024).toFixed(2)} KB`
                        : `${(item.size / (1024 * 1024)).toFixed(2)} MB`}
                    </span>
                  ) : (
                    "-"
                  )}
                </td>
                <td className="py-2 px-4 text-gray-500 text-xs">
                  {item.timestamp}
                </td>
                <td className="py-2 px-4">
                  <a
                    href={`https://gateway.pinata.cloud/ipfs/${item.cid}`}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="inline-flex items-center gap-1 text-blue-600 hover:underline"
                  >
                    <Link2 className="h-4 w-4" />
                    Open
                  </a>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

UploadHistory.propTypes = {
  history: PropTypes.arrayOf(
    PropTypes.shape({
      id: PropTypes.oneOfType([PropTypes.string, PropTypes.number]).isRequired,
      fileName: PropTypes.string.isRequired,
      cid: PropTypes.string.isRequired,
      timestamp: PropTypes.oneOfType([PropTypes.string, PropTypes.number])
        .isRequired,
    })
  ).isRequired,
};

export default UploadHistory;
