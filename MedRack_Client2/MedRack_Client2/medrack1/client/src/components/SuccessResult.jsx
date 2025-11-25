
import PropTypes from "prop-types";
import { CheckCircle, Copy } from "lucide-react";

const SuccessResult = ({ uploadResult, formatFileSize, copyToClipboard }) => {
  if (!uploadResult) return null;

  return (
    <div className="mt-6 p-6 bg-green-50 border border-green-200 rounded-lg">
      <div className="flex items-start space-x-3">
        <CheckCircle className="h-6 w-6 text-green-500 flex-shrink-0" />
        <div className="flex-1">
          <h3 className="text-green-800 font-medium text-lg mb-3">
            File Uploaded Successfully!
          </h3>

          <div className="space-y-3">
            <div className="bg-white p-3 rounded border">
              <label className="text-sm font-medium text-gray-600">
                IPFS Hash (CID)
              </label>
              <div className="flex items-center space-x-2 mt-1">
                <code className="bg-gray-100 px-2 py-1 rounded text-sm flex-1">
                  {uploadResult.IpfsHash}
                </code>
                <button
                  onClick={() => copyToClipboard(uploadResult.IpfsHash)}
                  className="p-1 text-gray-500 hover:text-gray-700"
                  title="Copy CID"
                >
                  <Copy className="h-4 w-4" />
                </button>
              </div>
            </div>

            <div className="bg-white p-3 rounded border">
              <label className="text-sm font-medium text-gray-600">
                IPFS Gateway URL
              </label>
              <div className="flex items-center space-x-2 mt-1">
                <code className="bg-gray-100 px-2 py-1 rounded text-sm flex-1 break-all">
                  https://gateway.pinata.cloud/ipfs/{uploadResult.IpfsHash}
                </code>
                <button
                  onClick={() =>
                    copyToClipboard(
                      `https://gateway.pinata.cloud/ipfs/${uploadResult.IpfsHash}`
                    )
                  }
                  className="p-1 text-gray-500 hover:text-gray-700"
                  title="Copy URL"
                >
                  <Copy className="h-4 w-4" />
                </button>
              </div>
            </div>

            {uploadResult.PinSize && (
              <div className="bg-white p-3 rounded border">
                <label className="text-sm font-medium text-gray-600">
                  Pin Size
                </label>
                <div className="mt-1">
                  <code className="bg-gray-100 px-2 py-1 rounded text-sm">
                    {formatFileSize(uploadResult.PinSize)}
                  </code>
                </div>
              </div>
            )}
          </div>
        </div>
      </div>
    </div>
  );
};

SuccessResult.propTypes = {
  uploadResult: PropTypes.shape({
    IpfsHash: PropTypes.string,
    PinSize: PropTypes.number,
  }),
  formatFileSize: PropTypes.func.isRequired,
  copyToClipboard: PropTypes.func.isRequired,
};


export default SuccessResult;
